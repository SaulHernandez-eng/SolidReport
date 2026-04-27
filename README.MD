# 📊 Sistema de Generación de Reportes Pro

Este es un proyecto educativo desarrollado en **Java** que implementa una interfaz gráfica funcional utilizando **Swing**. El objetivo principal es demostrar la aplicación práctica de patrones de diseño y principios de arquitectura limpia.

---

## 🛠️ Tecnologías y Conceptos Aplicados

El código está diseñado bajo los siguientes estándares:

### 🔹 Principios SOLID
*   **SRP (Responsabilidad Única):** Separación clara entre la lógica de negocio, la persistencia de datos y la interfaz de usuario (UI).
*   **LSP (Sustitución de Liskov) y DIP (Inversión de Dependencias):** Implementación de interfaces para desacoplar el servicio principal de los tipos de reporte específicos.

### 🔹 Patrones de Diseño
*   **Strategy:** Permite definir diferentes algoritmos de generación de reportes (Web, Print, Excel) de forma intercambiable.
*   **Factory:** Facilita la creación dinámica de objetos basada en tipos previamente registrados.

### 🔹 Interfaz Gráfica
*   Uso de componentes avanzados como `JFrame`, `JButton`, `JTextArea` y `JOptionPane` para ofrecer una experiencia de usuario interactiva y profesional.

---

## 🚀 Instalación y Ejecución

Para ejecutar este proyecto en tu máquina local, sigue estos pasos:

1.  **Requisitos:** Tener instalado el **JDK** (Java Development Kit) versión 8 o superior.
2.  **Preparación:** Asegúrate de que el archivo principal se llame exactamente `Main.java`.
3.  **Compilación:** Abre una terminal en la carpeta del proyecto y ejecuta:
    ```bash
    javac Main.java
    ```
4.  **Ejecución:** Lanza la aplicación con el siguiente comando:
    ```bash
    java Main
    ```

---

## 🖥️ Cómo funciona

Al iniciar la aplicación, se desplegará una ventana con tres opciones principales:

*   **Reporte Web:** Simula la generación de un reporte optimizado para navegadores modernos.
*   **Reporte Print:** Simula un formato listo para impresión física (PDF/A4).
*   **Reporte Excel:** Simula el cálculo de datos estructurados para hojas de cálculo.

> [!NOTE]
> Cada acción activa un `ReportService` que procesa la información, actualiza el área de visualización en tiempo real y muestra una notificación visual del "guardado" en la base de datos.
