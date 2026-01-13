

#include <Adafruit_Sensor.h>
#include <DHT.h>

// Definições de pinos
#define dht_opin 15       // Pino digital onde o DHT11 está conectado
#define type DHT11         // Tipo do sensor DHT (DHT11)
#define gas_opin 34        // Pino analógico do sensor de gás
#define amarelo 5        // LED amarelo (humidade)
#define verde 1          // LED verde (temperatura)
#define exaustor 9         // Pino do exaustor
#define ventilador 3       // Pino do ventilador

// Inicializa o sensor DHT
DHT sensor(dht_opin, type);

// Variáveis globais para armazenar leituras
float temp, hum, gas;      // Leituras atuais
float tempInicial, humInicial, gasInicial; // Leituras iniciais
unsigned long tempoAnteriorGas = 0;        // Para monitorar mudanças repentinas

void setup() {
  Serial.begin(9600);      // Inicializa a comunicação serial
  delay(500);

  // Inicializa o sensor DHT
  sensor.begin();
  Serial.println("Sistema de Monitoramento: Temperatura, Humidade e Gás\n");

  // Configuração dos pinos
  pinMode(verde, OUTPUT);        // LED verde (temperatura)
  pinMode(amarelo, OUTPUT);      // LED amarelo (humidade)
  pinMode(exaustor, OUTPUT);     // Exaustor
  pinMode(ventilador, OUTPUT);   // Ventilador

  digitalWrite(verde, LOW);
  digitalWrite(amarelo, LOW);
  digitalWrite(exaustor, LOW);
  digitalWrite(ventilador, LOW);

  // Leituras iniciais
  tempInicial = sensor.readTemperature();
  humInicial = sensor.readHumidity();
  gasInicial = analogRead(gas_opin);

  if (isnan(tempInicial) || isnan(humInicial)) {
    Serial.println("Erro ao ler valores iniciais do sensor!");
    tempInicial = humInicial = gasInicial = 0;
  } else {
    Serial.print("Temperatura inicial: "); Serial.println(tempInicial);
    Serial.print("Humidade inicial: "); Serial.println(humInicial);
    Serial.print("Gás inicial: "); Serial.println(gasInicial);
  }
}

void loop() {
  // Lê os valores dos sensores
  temp = sensor.readTemperature();
  hum = sensor.readHumidity();
  gas = analogRead(gas_opin);

  if (isnan(temp) || isnan(hum)) {
    Serial.println("Erro ao ler os valores dos sensores DHT!");
  } else {
    Serial.print("Humidade: "); Serial.print(hum); Serial.print("% ");
    Serial.print("Temperatura: "); Serial.print(temp); Serial.print(" ºC ");
    Serial.print("Gás: "); Serial.println(gas);

    // Controle do LED verde (temperatura > tempInicial + 1°C)
    digitalWrite(verde, temp > tempInicial + 1 ? HIGH : LOW);

    // Controle do LED amarelo (humidade > humInicial + 5%)
    digitalWrite(amarelo, hum > humInicial + 5 ? HIGH : LOW);

    // Sequência para temperatura > 5º acima do inicial
    if (temp > tempInicial + 5) {
      Serial.println("Temperatura elevada: Ativando exaustor e ventilador sequencialmente.");
      digitalWrite(exaustor, HIGH);
      delay(5000);
      digitalWrite(exaustor, LOW);

      digitalWrite(ventilador, HIGH);
      delay(5000);
      digitalWrite(ventilador, LOW);
    }

    // Sequência para humidade > 5% acima do inicial
    if (hum > humInicial + 5) {
      Serial.println("Humidade elevada: Ativando ventilador e exaustor sequencialmente.");
      digitalWrite(ventilador, HIGH);
      delay(10000);
      digitalWrite(ventilador, LOW);

      digitalWrite(exaustor, HIGH);
      delay(10000);
      digitalWrite(exaustor, LOW);
    }

    // Sequência para gás > 2% acima do inicial
    if (gas > gasInicial * 1.02) {
      Serial.println("Nível de gás elevado: Ativando ambos os ventiladores simultaneamente.");
      digitalWrite(exaustor, HIGH);
      digitalWrite(ventilador, HIGH);
      delay(10000);
      digitalWrite(exaustor, LOW);
      digitalWrite(ventilador, LOW);
    }

    // Monitoramento de mudanças repentinas (>30% por minuto)
    unsigned long tempoAtual = millis();
    if (tempoAtual - tempoAnteriorGas >= 60000) {  // A cada 1 minuto
      float variacaoGas = ((gas - gasInicial) / gasInicial) * 100;
      if (abs(variacaoGas) > 30) {
        Serial.println("Mudança repentina nos níveis de gás detectada. Ativando ambos os ventiladores.");
        digitalWrite(exaustor, HIGH);
        digitalWrite(ventilador, HIGH);
        delay(10000);
        digitalWrite(exaustor, LOW);
        digitalWrite(ventilador, LOW);
      }
      tempoAnteriorGas = tempoAtual;
    }
  }

  delay(1000);  // Aguarda 1 segundo antes de nova leitura
}