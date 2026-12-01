# RellotgeDigital - Tasca DI03

Component visual en Java (JavaBean) fet amb Swing a NetBeans. Mostra un rellotge digital en temps real i permet programar una alarma amb un missatge personalitzat.

---

## Com està fet

- **`AlarmaEvent`**: hereta d'`EventObject` i guarda les dades quan salta l'alarma (missatge, hora i minut).
- **`AlarmaListener`**: interfície amb el mètode `alarmaActivada(AlarmaEvent event)` per capturar l'alarma.
- **`RellotgeDigital`**: hereta de `JLabel` i usa un `javax.swing.Timer` d'1 segon per actualitzar l'hora i comprovar l'alarma.
- **`TestRellotgeFrame`**: formulari de prova amb el rellotge, botons per canviar el format i programar l'alarma, i un `JOptionPane` quan salta.

---

## Propietats

| Propietat | Tipus | Descripció |
|---|---|---|
| `format24H` | `boolean` | `true` per 24h, `false` per 12h. |
| `alarmaActiva` | `boolean` | Activa o desactiva l'alarma. |
| `horaAlarma` | `int` | Hora de l'alarma (0-23). |
| `minutAlarma` | `int` | Minut de l'alarma (0-59). |
| `missatgeAlarma` | `String` | Missatge que s'envia quan salta l'alarma. |

**Mètodes:** `addAlarmaListener(...)` i `removeAlarmaListener(...)`.

---

## Com afegir-lo a un altre projecte

1. Fes **Clean and Build** per generar el `.jar` a `target/`.
2. Al projecte de prova, afegeix el `.jar` a **Libraries > Add JAR/Folder...**
3. Ves a **Tools → Palette → Swing/AWT Components → Add from JAR...** i tria `RellotgeDigital`.
4. Arrossega el component al `JFrame` i configura'l des de **Properties**.

---

## Exemple d'ús per codi

```java
RellotgeDigital rellotge = new RellotgeDigital();
rellotge.setFormat24H(true);
rellotge.setHoraAlarma(10);
rellotge.setMinutAlarma(30);
rellotge.setMissatgeAlarma("Hora del descans!");
rellotge.setAlarmaActiva(true);

rellotge.addAlarmaListener(event -> {
    JOptionPane.showMessageDialog(null, event.getMissatge());
});
```
