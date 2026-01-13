CREATE TABLE BOM (
  Product_ID VARCHAR2(10) NOT NULL, 
  Part_ID VARCHAR2(10) NOT NULL, 
  Quantity NUMBER(11) NOT NULL, 
  PRIMARY KEY (Product_ID, Part_ID)
);

CREATE TABLE BOO (
  NumOperation NUMBER(10) NOT NULL, 
  Product_ID VARCHAR2(10) NOT NULL, 
  Operation_ID NUMBER(10) NOT NULL, 
  PRIMARY KEY (NumOperation, Product_ID)
);

CREATE TABLE Category (
  CategoryID NUMBER(11) GENERATED ALWAYS AS IDENTITY, 
  Name VARCHAR2(50) NOT NULL, 
  PRIMARY KEY (CategoryID)
);

CREATE TABLE Client (
  IDClient NUMBER(10) NOT NULL, 
  Name VARCHAR2(70) NOT NULL, 
  Country VARCHAR2(50) NOT NULL, 
  Adress VARCHAR2(200) NOT NULL, 
  ZIP VARCHAR2(10) NOT NULL, 
  Town VARCHAR2(50) NOT NULL, 
  VATIN VARCHAR2(15) NOT NULL, 
  Email VARCHAR2(50) NOT NULL, 
  Phone VARCHAR2(15) NOT NULL, 
  PRIMARY KEY (IDClient)
);

CREATE TABLE ClientOrder (
  Order_ID NUMBER(10) GENERATED ALWAYS AS IDENTITY, 
  IDClient NUMBER(10) NOT NULL, 
  OrderDate DATE NOT NULL, 
  DeliveryDate DATE NOT NULL, 
  PRIMARY KEY (Order_ID)
);

CREATE TABLE CountryCodes (
  Country VARCHAR2(50) NOT NULL, 
  ZIPFormat VARCHAR2(10) NOT NULL, 
  VATINFORMAT VARCHAR2(15) NOT NULL, 
  PhoneFormat VARCHAR2(15) NOT NULL, 
  PRIMARY KEY (Country)
);

CREATE TABLE Facility (
  Facility_ID NUMBER(10) GENERATED ALWAYS AS IDENTITY, 
  FacilityType_ID NUMBER(10) NOT NULL, 
  Name VARCHAR2(50) NOT NULL, 
  Description VARCHAR2(255) NOT NULL, 
  PRIMARY KEY (Facility_ID)
);

CREATE TABLE FacilityTypes (
  FacilityType_ID NUMBER(10) GENERATED ALWAYS AS IDENTITY, 
  Name VARCHAR2(50) NOT NULL, 
  PRIMARY KEY (FacilityType_ID)
);

CREATE TABLE Material (
  Part_ID VARCHAR2(10) NOT NULL, 
  Description VARCHAR2(255) NOT NULL, 
  PRIMARY KEY (Part_ID)
);

CREATE TABLE Operation (
  Operation_ID NUMBER(10) NOT NULL, 
  Description VARCHAR2(255) NOT NULL, 
  PRIMARY KEY (Operation_ID)
);

CREATE TABLE Operation_WorkstationTypes (
  Operation_ID NUMBER(10) NOT NULL, 
  WorkstationType_ID VARCHAR2(11) NOT NULL, 
  PRIMARY KEY (Operation_ID, WorkstationType_ID)
);

CREATE TABLE Product (
  Product_ID VARCHAR2(10) NOT NULL, 
  CategoryID NUMBER(11) NOT NULL, 
  Name VARCHAR2(255) NOT NULL, 
  PRIMARY KEY (Product_ID)
);

CREATE TABLE Product_List (
  Order_ID NUMBER(10) NOT NULL, 
  Product_ID VARCHAR2(10) NOT NULL, 
  Quantity NUMBER(10) NOT NULL, 
  PRIMARY KEY (Order_ID, Product_ID)
);

CREATE TABLE ProductDetails (
  Product_ID VARCHAR2(10) NOT NULL, 
  Capacity VARCHAR2(10) NOT NULL, 
  "Size" NUMBER(11) NOT NULL, 
  Material VARCHAR2(50) NOT NULL, 
  PRIMARY KEY (Product_ID)
);

CREATE TABLE Production_Order (
  ProductionOrderID NUMBER(10) GENERATED ALWAYS AS IDENTITY, 
  Order_ID NUMBER(10) NOT NULL, 
  Quantity NUMBER(10) NOT NULL, 
  StartDate DATE NOT NULL, 
  EndDate DATE NOT NULL, 
  PRIMARY KEY (ProductionOrderID)
);

CREATE TABLE Workstation (
  Workstation_ID NUMBER(10) NOT NULL, 
  WorkstationType_ID VARCHAR2(11) NOT NULL, 
  Facility_ID NUMBER(10) NOT NULL, 
  Name VARCHAR2(50) NOT NULL, 
  Description VARCHAR2(255) NOT NULL, 
  PRIMARY KEY (Workstation_ID)
);

CREATE TABLE WorkstationTypes (
  WorkstationType_ID VARCHAR2(11) NOT NULL, 
  Name VARCHAR2(50) NOT NULL, 
  PRIMARY KEY (WorkstationType_ID)
);

ALTER TABLE Workstation 
ADD CONSTRAINT FK_Workstation_Facility FOREIGN KEY (Facility_ID) REFERENCES Facility (Facility_ID);

ALTER TABLE ClientOrder 
ADD CONSTRAINT FK_ClientOrder_Client FOREIGN KEY (IDClient) REFERENCES Client (IDClient);

ALTER TABLE Facility 
ADD CONSTRAINT FK_Facility_FacilityTypes FOREIGN KEY (FacilityType_ID) REFERENCES FacilityTypes (FacilityType_ID);

ALTER TABLE Product_List 
ADD CONSTRAINT FK_ProductList_ClientOrder FOREIGN KEY (Order_ID) REFERENCES ClientOrder (Order_ID);

ALTER TABLE BOM 
ADD CONSTRAINT FK_BOM_Product FOREIGN KEY (Product_ID) REFERENCES Product (Product_ID);

ALTER TABLE BOO 
ADD CONSTRAINT FK_BOO_Product FOREIGN KEY (Product_ID) REFERENCES Product (Product_ID);

ALTER TABLE Production_Order 
ADD CONSTRAINT FK_ProductionOrder_ClientOrder FOREIGN KEY (Order_ID) REFERENCES ClientOrder (Order_ID);

ALTER TABLE Product_List 
ADD CONSTRAINT FK_ProductList_Product FOREIGN KEY (Product_ID) REFERENCES Product (Product_ID);

ALTER TABLE Product 
ADD CONSTRAINT FK_Product_Category FOREIGN KEY (CategoryID) REFERENCES Category (CategoryID);

ALTER TABLE ProductDetails 
ADD CONSTRAINT FK_ProductDetails_Product FOREIGN KEY (Product_ID) REFERENCES Product (Product_ID);

ALTER TABLE Operation_WorkstationTypes 
ADD CONSTRAINT FK_Operation_WorkstationTypes_Operation FOREIGN KEY (Operation_ID) REFERENCES Operation (Operation_ID);

ALTER TABLE Workstation 
ADD CONSTRAINT FK_Workstation_WorkstationTypes FOREIGN KEY (WorkstationType_ID) REFERENCES WorkstationTypes (WorkstationType_ID);

ALTER TABLE Operation_WorkstationTypes 
ADD CONSTRAINT FK_Operation_WorkstationTypes_WorkstationTypes FOREIGN KEY (WorkstationType_ID) REFERENCES WorkstationTypes (WorkstationType_ID);

ALTER TABLE BOM 
ADD CONSTRAINT FK_BOM_Material FOREIGN KEY (Part_ID) REFERENCES Material (Part_ID);

ALTER TABLE BOO 
ADD CONSTRAINT FK_BOO_Operation FOREIGN KEY (Operation_ID) REFERENCES Operation (Operation_ID);

ALTER TABLE Client 
ADD CONSTRAINT FK_Client_CountryCodes FOREIGN KEY (Country) REFERENCES CountryCodes (Country);


--data insert--

INSERT INTO FacilityTypes (Name) VALUES ('Manufacturing');

INSERT INTO Facility (FacilityType_ID, Name, Description) VALUES (1, 'Main Manufacturing Plant', 'The primary facility for manufacturing products.');

INSERT INTO WorkstationTypes (WorkstationType_ID, Name) VALUES ('A4578', '600t cold forging stamping press');
INSERT INTO WorkstationTypes (WorkstationType_ID, Name) VALUES ('A4588', '600t cold forging precision stamping press');
INSERT INTO WorkstationTypes (WorkstationType_ID, Name) VALUES ('A4598', '1000t cold forging precision stamping press');
INSERT INTO WorkstationTypes (WorkstationType_ID, Name) VALUES ('S3271', 'Handle rivet');
INSERT INTO WorkstationTypes (WorkstationType_ID, Name) VALUES ('K3675', 'Packaging');
INSERT INTO WorkstationTypes (WorkstationType_ID, Name) VALUES ('K3676', 'Packaging for large items');
INSERT INTO WorkstationTypes (WorkstationType_ID, Name) VALUES ('C5637', 'Border trimming');
INSERT INTO WorkstationTypes (WorkstationType_ID, Name) VALUES ('D9123', 'Spot welding');
INSERT INTO WorkstationTypes (WorkstationType_ID, Name) VALUES ('Q5478', 'Teflon application station');
INSERT INTO WorkstationTypes (WorkstationType_ID, Name) VALUES ('Q3547', 'Stainless steel polishing');
INSERT INTO WorkstationTypes (WorkstationType_ID, Name) VALUES ('T3452', 'Assembly T1');
INSERT INTO WorkstationTypes (WorkstationType_ID, Name) VALUES ('G9273', 'Circular glass cutting');
INSERT INTO WorkstationTypes (WorkstationType_ID, Name) VALUES ('G9274', 'Glass trimming');

INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (9875, 'A4578', 1, 'Press 01', '220-630t cold forging press');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (9886, 'A4578', 1, 'Press 02', '220-630t cold forging press');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (9847, 'A4588', 1, 'Press 03', '220-630t precision cold forging press');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (9855, 'A4588', 1, 'Press 04', '160-1000t precision cold forging press');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (8541, 'S3271', 1, 'Rivet 02', 'Rivet station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (8543, 'S3271', 1, 'Rivet 03', 'Rivet station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (6814, 'K3675', 1, 'Packaging 01', 'Packaging station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (6815, 'K3675', 1, 'Packaging 02', 'Packaging station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (6816, 'K3675', 1, 'Packaging 03', 'Packaging station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (6821, 'K3675', 1, 'Packaging 04', 'Packaging station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (6822, 'K3676', 1, 'Packaging 05', 'Packaging station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (8167, 'D9123', 1, 'Welding 01', 'Spot welding station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (8170, 'D9123', 1, 'Welding 02', 'Spot welding station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (8171, 'D9123', 1, 'Welding 03', 'Spot welding station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (7235, 'T3452', 1, 'Assembly 01', 'Product assembly station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (7236, 'T3452', 1, 'Assembly 02', 'Product assembly station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (7238, 'T3452', 1, 'Assembly 03', 'Product assembly station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (5124, 'C5637', 1, 'Trimming 01', 'Metal trimming station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (4123, 'Q3547', 1, 'Polishing 01', 'Metal polishing station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (4124, 'Q3547', 1, 'Polishing 02', 'Metal polishing station');
INSERT INTO Workstation (Workstation_ID, WorkstationType_ID, Facility_ID, Name, Description) VALUES (4125, 'Q3547', 1, 'Polishing 03', 'Metal polishing station');

INSERT INTO Operation (Operation_ID, Description) VALUES (5647, 'Disc cutting');
INSERT INTO Operation (Operation_ID, Description) VALUES (5649, 'Initial pot base pressing');
INSERT INTO Operation (Operation_ID, Description) VALUES (5651, 'Final pot base pressing');
INSERT INTO Operation (Operation_ID, Description) VALUES (5653, 'Pot base finishing');
INSERT INTO Operation (Operation_ID, Description) VALUES (5655, 'Lid pressing');
INSERT INTO Operation (Operation_ID, Description) VALUES (5657, 'Lid finishing');
INSERT INTO Operation (Operation_ID, Description) VALUES (5659, 'Pot handles riveting');
INSERT INTO Operation (Operation_ID, Description) VALUES (5661, 'Lid handle screw');
INSERT INTO Operation (Operation_ID, Description) VALUES (5663, 'Pot test and packaging');
INSERT INTO Operation (Operation_ID, Description) VALUES (5665, 'Handle welding');
INSERT INTO Operation (Operation_ID, Description) VALUES (5667, 'Lid polishing');
INSERT INTO Operation (Operation_ID, Description) VALUES (5669, 'Pot base polishing');
INSERT INTO Operation (Operation_ID, Description) VALUES (5671, 'Teflon painting');

INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5647, 'A4578');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5647, 'A4588');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5647, 'A4598');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5649, 'A4588');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5649, 'A4598');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5651, 'A4588');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5651, 'A4598');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5653, 'C5637');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5655, 'A4588');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5655, 'A4598');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5657, 'C5637');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5659, 'S3271');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5661, 'T3452');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5663, 'K3675');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5665, 'D9123');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5667, 'Q3547');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5669, 'Q3547');
INSERT INTO Operation_WorkstationTypes (Operation_ID, WorkstationType_ID) VALUES (5671, 'Q5478');

INSERT INTO Category (Name) VALUES ('Pot');
INSERT INTO Category (Name) VALUES ('Sauce Pan');
INSERT INTO Category (Name) VALUES ('Lid');

INSERT INTO Product (Product_ID, CategoryID, Name) VALUES ('AS12945T22', 1, 'La Belle 22 5l pot');
INSERT INTO Product (Product_ID, CategoryID, Name) VALUES ('AS12945S22', 1, 'Pro 22 5l pot');
INSERT INTO Product (Product_ID, CategoryID, Name) VALUES ('AS12945S20', 1, 'Pro 20 3l pot');
INSERT INTO Product (Product_ID, CategoryID, Name) VALUES ('AS12945S17', 1, 'Pro 17 2l sauce pan');
INSERT INTO Product (Product_ID, CategoryID, Name) VALUES ('AS12945S48', 1, 'Pro 17 lid');
INSERT INTO Product (Product_ID, CategoryID, Name) VALUES ('AS12945G48', 1, 'Pro Clear 17 lid');

INSERT INTO ProductDetails (Product_ID, Capacity, "Size", Material) VALUES ('AS12945T22', '5l', 22, 'Aluminium and Teflon non stick');  
INSERT INTO ProductDetails (Product_ID, Capacity, "Size", Material) VALUES ('AS12945S22', '5l', 22, 'Stainless Steel');       
INSERT INTO ProductDetails (Product_ID, Capacity, "Size", Material) VALUES ('AS12945S20', '3l', 20, 'Stainless Steel');        
INSERT INTO ProductDetails (Product_ID, Capacity, "Size", Material) VALUES ('AS12945S17', '2l', 17, 'Stainless Steel');        
INSERT INTO ProductDetails (Product_ID, Capacity, "Size", Material) VALUES ('AS12945S48', 'N/A', 17, 'Stainless Steel');       
INSERT INTO ProductDetails (Product_ID, Capacity, "Size", Material) VALUES ('AS12945G48', 'N/A', 17, 'Glass');                  

INSERT INTO CountryCodes (Country, ZIPFormat, VATINFORMAT, PhoneFormat) VALUES ('Portugal', '####-###', 'PT#########', '+351#########');
INSERT INTO CountryCodes (Country, ZIPFormat, VATINFORMAT, PhoneFormat) VALUES ('Czechia', '### ##', 'CZ##########', '+420#########');

INSERT INTO Client (IDClient, Name, VATIN, Adress, ZIP, Town, Country, Email, Phone) VALUES (456, 'Carvalho & Carvalho, Lda', 'PT501245987', 'Tv. Augusto Lessa 23', '4200-047', 'Porto', 'Portugal', 'carvalhoecarvalho@gmail.com', '+351937050588');
INSERT INTO Client (IDClient, Name, VATIN, Adress, ZIP, Town, Country, Email, Phone) VALUES (785, 'Tudo para a casa, Lda', 'PT501245488', 'R. Dr. Barros 93', '4465-219', 'São Mamede de Infesta', 'Portugal', 'tudoparaacasa@gmail.com', '+351937050589');
INSERT INTO Client (IDClient, Name, VATIN, Adress, ZIP, Town, Country, Email, Phone) VALUES (657, 'Sair de Cena', 'PT501242417', 'EDIFICIO CRISTAL lj18, R. António Correia de Carvalho 88', '4400-023', 'Vila Nova de Gaia', 'Portugal', 'sairdecena@gmail.com', '+351937050590');
INSERT INTO Client (IDClient, Name, VATIN, Adress, ZIP, Town, Country, Email, Phone) VALUES (348, 'U Fleku', 'CZ6451237810', 'Křemencova 11', '110 00', 'Nové Město', 'Czechia', 'ufleku@gmail.com', '+420123123123');

INSERT INTO ClientOrder (IDClient, OrderDate, DeliveryDate) VALUES (785, TO_DATE('15/09/2024', 'DD/MM/YYYY'), TO_DATE('23/09/2024', 'DD/MM/YYYY'));
INSERT INTO ClientOrder (IDClient, OrderDate, DeliveryDate) VALUES (657, TO_DATE('15/09/2024', 'DD/MM/YYYY'), TO_DATE('25/09/2024', 'DD/MM/YYYY'));
INSERT INTO ClientOrder (IDClient, OrderDate, DeliveryDate) VALUES (348, TO_DATE('15/09/2024', 'DD/MM/YYYY'), TO_DATE('25/09/2024', 'DD/MM/YYYY'));
INSERT INTO ClientOrder (IDClient, OrderDate, DeliveryDate) VALUES (785, TO_DATE('18/09/2024', 'DD/MM/YYYY'), TO_DATE('25/09/2024', 'DD/MM/YYYY'));
INSERT INTO ClientOrder (IDClient, OrderDate, DeliveryDate) VALUES (657, TO_DATE('18/09/2024', 'DD/MM/YYYY'), TO_DATE('25/09/2024', 'DD/MM/YYYY'));
INSERT INTO ClientOrder (IDClient, OrderDate, DeliveryDate) VALUES (348, TO_DATE('18/09/2024', 'DD/MM/YYYY'), TO_DATE('26/09/2024', 'DD/MM/YYYY'));
INSERT INTO ClientOrder (IDClient, OrderDate, DeliveryDate) VALUES (456, TO_DATE('21/09/2024', 'DD/MM/YYYY'), TO_DATE('26/09/2024', 'DD/MM/YYYY'));

INSERT INTO Product_List (Order_ID, Product_ID, Quantity) VALUES (1, 'AS12945S22', 5);
INSERT INTO Product_List (Order_ID, Product_ID, Quantity) VALUES (1, 'AS12945S20', 15);
INSERT INTO Product_List (Order_ID, Product_ID, Quantity) VALUES (2, 'AS12945S22', 10);
INSERT INTO Product_List (Order_ID, Product_ID, Quantity) VALUES (3, 'AS12945S22', 10);
INSERT INTO Product_List (Order_ID, Product_ID, Quantity) VALUES (3, 'AS12945S20', 10);
INSERT INTO Product_List (Order_ID, Product_ID, Quantity) VALUES (4, 'AS12945S22', 4);
INSERT INTO Product_List (Order_ID, Product_ID, Quantity) VALUES (5, 'AS12945S22', 12);
INSERT INTO Product_List (Order_ID, Product_ID, Quantity) VALUES (6, 'AS12945S22', 8);
INSERT INTO Product_List (Order_ID, Product_ID, Quantity) VALUES (7, 'AS12945S22', 7);

INSERT INTO Material (Part_ID, Description) VALUES ('PN12344A21', 'Screw M6 35 mm');
INSERT INTO Material (Part_ID, Description) VALUES ('PN52384R50', '300x300 mm 5mm stainless steel sheet');
INSERT INTO Material (Part_ID, Description) VALUES ('PN52384R10', '300x300 mm 1mm stainless steel sheet');
INSERT INTO Material (Part_ID, Description) VALUES ('PN18544A21', 'Rivet 6 mm');
INSERT INTO Material (Part_ID, Description) VALUES ('PN18544C21', 'Stainless steel handle model U6');
INSERT INTO Material (Part_ID, Description) VALUES ('PN18324C54', 'Stainless steel handle model R12');
INSERT INTO Material (Part_ID, Description) VALUES ('PN18324C51', 'Stainless steel handle model R12');

INSERT INTO BOM (Product_ID, Part_ID, Quantity) VALUES ('AS12945S22', 'PN12344A21', 1);
INSERT INTO BOM (Product_ID, Part_ID, Quantity) VALUES ('AS12945S22', 'PN52384R50', 1);
INSERT INTO BOM (Product_ID, Part_ID, Quantity) VALUES ('AS12945S22', 'PN52384R10', 1);
INSERT INTO BOM (Product_ID, Part_ID, Quantity) VALUES ('AS12945S22', 'PN18544A21', 4);
INSERT INTO BOM (Product_ID, Part_ID, Quantity) VALUES ('AS12945S22', 'PN18544C21', 2);
INSERT INTO BOM (Product_ID, Part_ID, Quantity) VALUES ('AS12945S22', 'PN18324C54', 1);
INSERT INTO BOM (Product_ID, Part_ID, Quantity) VALUES ('AS12945S20', 'PN12344A21', 1);
INSERT INTO BOM (Product_ID, Part_ID, Quantity) VALUES ('AS12945S20', 'PN52384R50', 1);
INSERT INTO BOM (Product_ID, Part_ID, Quantity) VALUES ('AS12945S20', 'PN52384R10', 1);
INSERT INTO BOM (Product_ID, Part_ID, Quantity) VALUES ('AS12945S20', 'PN18544A21', 4);
INSERT INTO BOM (Product_ID, Part_ID, Quantity) VALUES ('AS12945S20', 'PN18544C21', 2);
INSERT INTO BOM (Product_ID, Part_ID, Quantity) VALUES ('AS12945S20', 'PN18324C51', 1);

INSERT INTO BOO (Product_ID, Operation_ID, NumOperation) VALUES ('AS12945S22', 5647, 1);
INSERT INTO BOO (Product_ID, Operation_ID, NumOperation) VALUES ('AS12945S22', 5647, 2);
INSERT INTO BOO (Product_ID, Operation_ID, NumOperation) VALUES ('AS12945S22', 5649, 3);
INSERT INTO BOO (Product_ID, Operation_ID, NumOperation) VALUES ('AS12945S22', 5651, 4);
INSERT INTO BOO (Product_ID, Operation_ID, NumOperation) VALUES ('AS12945S22', 5653, 5);
INSERT INTO BOO (Product_ID, Operation_ID, NumOperation) VALUES ('AS12945S22', 5659, 6);
INSERT INTO BOO (Product_ID, Operation_ID, NumOperation) VALUES ('AS12945S22', 5669, 7);
INSERT INTO BOO (Product_ID, Operation_ID, NumOperation) VALUES ('AS12945S22', 5655, 8);
INSERT INTO BOO (Product_ID, Operation_ID, NumOperation) VALUES ('AS12945S22', 5657, 9);
INSERT INTO BOO (Product_ID, Operation_ID, NumOperation) VALUES ('AS12945S22', 5661, 10);
INSERT INTO BOO (Product_ID, Operation_ID, NumOperation) VALUES ('AS12945S22', 5667, 11);
INSERT INTO BOO (Product_ID, Operation_ID, NumOperation) VALUES ('AS12945S22', 5663, 12);

--US05
SELECT c.Name AS CustomerName, p.Name AS ProductName, pl.Quantity AS Quantity, co.DeliveryDate AS DeliveryDate
FROM ClientOrder co
JOIN Product_List pl ON co.Order_ID = pl.Order_ID
JOIN Client c ON co.IDClient = c.IDClient
JOIN Product p ON pl.Product_ID = p.Product_ID
WHERE co.DeliveryDate BETWEEN TO_DATE('2024-09-23', 'YYYY-MM-DD') AND TO_DATE('2024-09-25', 'YYYY-MM-DD')
ORDER BY c.Name;

--US06
SELECT co.Order_ID AS Order_ID, wt.Name AS "WorkstationType Name" 
FROM ClientOrder co
JOIN Product_List pl ON co.Order_ID = pl.Order_ID
JOIN Product p ON pl.Product_ID = p.Product_ID
JOIN BOO b ON p.Product_ID = b.Product_ID
JOIN Operation o ON b.Operation_ID = o.Operation_ID
JOIN Operation_WorkstationTypes ows ON o.Operation_ID = ows.Operation_ID
JOIN WorkstationTypes wt ON ows.WorkstationType_ID = wt.WorkstationType_ID
WHERE co.Order_ID = 1
GROUP BY co.Order_ID, wt.Name
ORDER BY co.Order_ID, wt.Name;

--US07
SELECT co.Order_ID AS Order_ID, m.Description AS Description, SUM(b.Quantity) AS TotalQuantity
FROM ClientOrder co
JOIN Product_List pl ON co.Order_ID = pl.Order_ID
JOIN Product p ON pl.Product_ID = p.Product_ID
JOIN BOM b ON p.Product_ID = b.Product_ID
JOIN Material m ON b.Part_ID = m.Part_ID
WHERE co.Order_ID = 1
GROUP BY co.Order_ID, m.Description
ORDER BY 3 DESC;

--US08

SELECT o.Operation_ID, o.Description AS OperationDescription, wt.Name AS WorkstationTypeName
FROM Operation o
JOIN Operation_WorkstationTypes ows ON o.Operation_ID = ows.Operation_ID
JOIN WorkstationTypes wt ON ows.WorkstationType_ID = wt.WorkstationType_ID
ORDER BY o.Description, wt.Name;

--US09
Select p.Name, o.Description AS OperationDescription, wt.Name AS WorkstationTypeName
From Product p
JOIN BOO b on p.Product_ID = b.Product_ID
JOIN Operation o on b.Operation_ID = o.Operation_ID
JOIN Operation_WorkstationTypes owt on o.Operation_ID = owt.Operation_ID
JOIN WorkstationTypes wt on owt.WorkstationType_ID = wt.WorkstationType_ID
WHERE p.Product_ID = 'AS12945S22'
ORDER BY b.NumOperation;

--USBD13
CREATE OR REPLACE FUNCTION GetProductOperations (
    p_PartID IN VARCHAR2
) RETURN SYS_REFCURSOR AS
    v_cursor SYS_REFCURSOR;
BEGIN
OPEN v_cursor FOR
SELECT
    p.Part_ID,
    o.Description AS Operation_Description,
    wt.Name AS Workstation_Type,
    bi.Input_ID,
    i.Quantity AS Input_Quantity,
    i.Unit AS Input_Unit,
    ou.Output_ID,
    ou.Quantity AS Output_Quantity,
    ou.Unit AS Output_Unit
FROM
    Part p
        JOIN
    BOO b ON p.Part_ID = b.Parent_ID
        JOIN
    OperationType o ON b.OperationType_ID = o.OperationType_ID
        JOIN
    Operation_WorkstationTypes ow ON o.OperationType_ID = ow.OperationType_ID
        JOIN
    WorkstationTypes wt ON ow.WorkstationType_ID = wt.WorkstationType_ID
        LEFT JOIN
    BOO_Input bi ON b.Parent_ID = bi.Parent_ID AND b.Operation_ID = bi.Operation_ID
        LEFT JOIN
    Input i ON bi.Input_ID = i.Input_ID
        LEFT JOIN
    Output ou ON b.Parent_ID = ou.Parent_ID AND b.Operation_ID = ou.Operation_ID
WHERE
    p.Part_ID = p_PartID
    START WITH p.Part_ID = p_PartID
CONNECT BY PRIOR p.Part_ID = (SELECT Parent_Part_ID FROM BOM WHERE Part_ID = p.Part_ID)
ORDER SIBLINGS BY b.Operation_ID;

RETURN v_cursor;
END;
/
DECLARE
c_operations SYS_REFCURSOR;
    v_PartID VARCHAR2(25) := 'AS12946S22'; -- Substitua com o ID do produto
    v_Part_ID VARCHAR2(25);
    v_Operation_Description VARCHAR2(255);
    v_Workstation_Type VARCHAR2(50);
    v_Input_ID NUMBER;
    v_Input_Quantity NUMBER;
    v_Input_Unit VARCHAR2(20);
    v_Output_ID VARCHAR2(25);
    v_Output_Quantity NUMBER;
    v_Output_Unit VARCHAR2(20);
BEGIN
    c_operations := GetProductOperations(v_PartID);

    LOOP
FETCH c_operations INTO v_Part_ID, v_Operation_Description, v_Workstation_Type,
                              v_Input_ID, v_Input_Quantity, v_Input_Unit,
                              v_Output_ID, v_Output_Quantity, v_Output_Unit;
        EXIT WHEN c_operations%NOTFOUND;

        -- Exibe os dados no console do DBMS_OUTPUT
        DBMS_OUTPUT.PUT_LINE('Part_ID: ' || v_Part_ID ||
                             ', Operation: ' || v_Operation_Description ||
                             ', Workstation Type: ' || v_Workstation_Type ||
                             ', Input: ' || v_Input_ID ||
                             ', Input Quantity: ' || v_Input_Quantity ||
                             ', Input Unit: ' || v_Input_Unit ||
                             ', Output: ' || v_Output_ID ||
                             ', Output Quantity: ' || v_Output_Quantity ||
                             ', Output Unit: ' || v_Output_Unit);
END LOOP;

CLOSE c_operations;
END;
/

--USBD18
CREATE OR REPLACE FUNCTION DeactivateCustomer(
    vcustomer IN NUMBER
) RETURN VARCHAR2
IS
    PRAGMA AUTONOMOUS_TRANSACTION;
    v_customer_exists NUMBER;
    v_customer_orders NUMBER;
    v_customer_status NUMBER;

BEGIN

    -- Verificar se o cliente existe na tabela Client
SELECT COUNT(*) INTO v_customer_exists
FROM Client
WHERE IDClient = vcustomer;

IF v_customer_exists = 0 THEN
        RETURN 'Error: Customer does not exist';
END IF;

    -- Verificar se o cliente tem pedidos não entregues
SELECT COUNT(*) INTO v_customer_orders
FROM ClientOrder
WHERE IDClient = vcustomer
  AND DeliveryDate > SYSDATE;

IF v_customer_orders > 0 THEN
        RETURN 'Error: Customer has ' || TO_CHAR(v_customer_orders) || ' order(s) not delivered';
END IF;

    -- Verificar o status do cliente (ativo ou inativo)
SELECT Status INTO v_customer_status
FROM Client
WHERE IDClient = vcustomer;

IF v_customer_status = 0 THEN
        RETURN 'Error: Customer is already deactivated';
END IF;

    -- Atualizar o cliente para status inativo (0)
UPDATE Client
SET Status = 0
WHERE IDClient = vcustomer;

COMMIT;

RETURN 'Success: Deactivated customer: ' || TO_CHAR(vcustomer);

EXCEPTION
    WHEN OTHERS THEN
        -- Em caso de erro, realizar rollback e retornar a mensagem de erro
        ROLLBACK;
RETURN 'Error: ' || SQLERRM;
END;
/
