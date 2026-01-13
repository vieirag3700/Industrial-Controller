#include <Adafruit_Sensor.h>
#include <DHT.h>

// Pin Definitions
#define DHTPIN 15         // GPIO pin connected to the DHT sensor
#define DHTTYPE DHT11     // DHT 11
#define TEMP_LED_PIN 1       // GPIO pin connected to the temperature LED (verde)
#define HUM_LED_PIN 5        // GPIO pin connected to the humidity LED (amarelo)

DHT dht(DHTPIN, DHTTYPE);

float initialTemp = 0.0;   // Initial temperature reading
float initialHum = 0.0;    // Initial humidity reading

void setup() {
  Serial.begin(9600);         // Initialize serial communication at 9600 baud rate
  Serial.println("Initializing DHT11 sensor...");
  dht.begin();                 // Initialize the DHT11 sensor

  pinMode(TEMP_LED_PIN, OUTPUT);    // Set the temperature LED pin as an output
  digitalWrite(TEMP_LED_PIN, LOW);  // Ensure the LED is off initially

  pinMode(HUM_LED_PIN, OUTPUT);    // Set the humidity LED pin as an output
  digitalWrite(HUM_LED_PIN, LOW);  // Ensure the LED is off initially

  // Read initial values for temperature and humidity
  Serial.println("Reading initial temperature and humidity...");
  delay(2000); // Wait for the sensor to stabilize
  initialTemp = dht.readTemperature();
  initialHum = dht.readHumidity();

  // Ensure valid initial readings
  if (isnan(initialTemp) || isnan(initialHum)) {
    Serial.println("Failed to read initial values from DHT11 sensor!");
    initialTemp = 0.0;
    initialHum = 0.0;
  } else {
    Serial.print("Initial Temperature: ");
    Serial.println(initialTemp);
    Serial.print("Initial Humidity: ");
    Serial.println(initialHum);
  }
  Serial.println("Setup complete!");
}

void loop() {
  Serial.write(27);
  delay(10000);  // Wait 10 seconds between readings

  Serial.println("Attempting to read from DHT11 sensor...");
  
  float humidity = dht.readHumidity();
  float temperature = dht.readTemperature();

  if (isnan(humidity) || isnan(temperature)) {
    Serial.println("Failed to read from DHT11 sensor!");
    return;
  }

  // Print readings to the Serial Monitor
  Serial.print("Humidity: ");
  Serial.print(humidity);
  Serial.print(" %\t");
  Serial.print("Temperature: ");
  Serial.print(temperature);
  Serial.println(" °C");

  // Check if temperature is 5 ºC higher than the initial reading
  if (temperature > initialTemp + 5) {
    Serial.println("Temperature is 5 ºC above the initial reading. Turning on TEMP LED.");
    Serial.print("Temperature when LED turned on this occurs: ");
    Serial.print(temperature);
    digitalWrite(TEMP_LED_PIN, HIGH);  // Turn temperature LED on
  } else {
    digitalWrite(TEMP_LED_PIN, LOW);   // Turn temperature LED off
  }

  // Check if humidity is 5% higher than the initial reading
  if (humidity > initialHum + 5) {
    Serial.println("Humidity is 5% above the initial reading. Turning on HUM LED.");
      Serial.print("Humdity when LED turned on this occurs: ");
      Serial.print(humidity);
    digitalWrite(HUM_LED_PIN, HIGH);  // Turn humidity LED on
  } else {
    digitalWrite(HUM_LED_PIN, LOW);   // Turn humidity LED off
  }
}