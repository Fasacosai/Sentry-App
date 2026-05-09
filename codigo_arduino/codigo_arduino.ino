#include <SoftwareSerial.h>

// Pines
#define PIR_PIN 4
#define LED_PIN 13

// Bluetooth (RX, TX)
SoftwareSerial BT(10, 11);

int estadoPIR = 0;
char datoBT = '0';

void setup() {
  pinMode(PIR_PIN, INPUT);
  pinMode(LED_PIN, OUTPUT);

  Serial.begin(9600);
  BT.begin(9600);

  digitalWrite(LED_PIN, LOW);

  Serial.println("Sistema iniciado");
}

void loop() {

  // Leer sensor PIR
  estadoPIR = digitalRead(PIR_PIN);

  // Mostrar en Serial (DEBUG)
  Serial.println(estadoPIR);

  // Enviar estado por Bluetooth
  if (estadoPIR == HIGH) {
    BT.println("1");
  } else {
    BT.println("0");
  }

  // Leer dato recibido por Bluetooth
  if (BT.available()) {
    datoBT = BT.read();
    Serial.print("BT recibido: ");
    Serial.println(datoBT);
  }

  // Lógica de control del LED
  if (datoBT == '1' && estadoPIR == HIGH) {
    digitalWrite(LED_PIN, HIGH);
  } else {
    digitalWrite(LED_PIN, LOW);
  }

  delay(300);
}