/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medina_piconi_nahuel_dl03_tasca.component;

import java.awt.Font;
import java.beans.Beans;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.time.Clock;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import medina_piconi_nahuel_dl03_tasca.dto.AlarmaEvent;

/**
 *
 * @author gerre
 */
public class RellotgeDigital extends JLabel implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final DateTimeFormatter FORMATTER_24H = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter FORMATTER_12H =
            DateTimeFormatter.ofPattern("hh:mm:ss a", Locale.ENGLISH);

    private boolean format24H = true;
    private boolean alarmaActiva = false;
    private int horaAlarma = 0;
    private int minutAlarma = 0;
    private String missatgeAlarma = "Alarma activada!";

    private transient Clock clock;
    private transient Timer timer;
    private transient boolean alarmaJaDisparada = false;

    public RellotgeDigital() {
        this(Clock.systemDefaultZone());
    }

    RellotgeDigital(Clock clock) {
        this.clock = clock != null ? clock : Clock.systemDefaultZone();
        inicialitzarAspecte();
        inicialitzarTemporitzador();
        actualitzarHora();
    }

    private void inicialitzarAspecte() {
        setHorizontalAlignment(SwingConstants.CENTER);
        setFont(new Font(Font.MONOSPACED, Font.BOLD, 32));
    }

    private void inicialitzarTemporitzador() {
        timer = new Timer(1000, e -> actualitzarHora());
        timer.setRepeats(true);
        timer.start();
    }
    
    public final void actualitzarHora() {
        LocalTime ara = LocalTime.now(clock);
        DateTimeFormatter formatter = format24H ? FORMATTER_24H : FORMATTER_12H;
        setText(ara.format(formatter));
        comprovarAlarma(ara);
    }

    private void comprovarAlarma(LocalTime ara) {
        if (Beans.isDesignTime() || !alarmaActiva) {
            alarmaJaDisparada = false;
            return;
        }
        boolean coincideix = ara.getHour() == horaAlarma && ara.getMinute() == minutAlarma;
        if (coincideix) {
            if (!alarmaJaDisparada) {
                alarmaJaDisparada = true;
                dispararAlarma(new AlarmaEvent(this, missatgeAlarma, horaAlarma, minutAlarma));
            }
        } else {
            alarmaJaDisparada = false;
        }
    }

    private void dispararAlarma(AlarmaEvent event) {
        for (AlarmaListener listener : listenerList.getListeners(AlarmaListener.class)) {
            listener.alarmaActivada(event);
        }
    }

    public void addAlarmaListener(AlarmaListener listener) {
        if (listener != null) {
            listenerList.add(AlarmaListener.class, listener);
        }
    }

    public void removeAlarmaListener(AlarmaListener listener) {
        if (listener != null) {
            listenerList.remove(AlarmaListener.class, listener);
        }
    }

    public void aturarRellotge() {
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }
    }

    void setClock(Clock clock) {
        this.clock = clock != null ? clock : Clock.systemDefaultZone();
        actualitzarHora();
    }

    public boolean isFormat24H() {
        return format24H;
    }

    public void setFormat24H(boolean format24H) {
        boolean antic = this.format24H;
        this.format24H = format24H;
        firePropertyChange("format24H", antic, format24H);
        actualitzarHora();
    }

    public boolean isAlarmaActiva() {
        return alarmaActiva;
    }

    public void setAlarmaActiva(boolean alarmaActiva) {
        boolean antic = this.alarmaActiva;
        this.alarmaActiva = alarmaActiva;
        this.alarmaJaDisparada = false;
        firePropertyChange("alarmaActiva", antic, alarmaActiva);
    }

    public int getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(int horaAlarma) {
        if (horaAlarma < 0 || horaAlarma > 23) {
            throw new IllegalArgumentException("L'hora de l'alarma ha d'estar entre 0 i 23.");
        }
        int antic = this.horaAlarma;
        this.horaAlarma = horaAlarma;
        this.alarmaJaDisparada = false;
        firePropertyChange("horaAlarma", antic, horaAlarma);
    }

    public int getMinutAlarma() {
        return minutAlarma;
    }

    public void setMinutAlarma(int minutAlarma) {
        if (minutAlarma < 0 || minutAlarma > 59) {
            throw new IllegalArgumentException("El minut de l'alarma ha d'estar entre 0 i 59.");
        }
        int antic = this.minutAlarma;
        this.minutAlarma = minutAlarma;
        this.alarmaJaDisparada = false;
        firePropertyChange("minutAlarma", antic, minutAlarma);
    }

    public String getMissatgeAlarma() {
        return missatgeAlarma;
    }

    public void setMissatgeAlarma(String missatgeAlarma) {
        String antic = this.missatgeAlarma;
        this.missatgeAlarma = missatgeAlarma != null ? missatgeAlarma : "";
        firePropertyChange("missatgeAlarma", antic, this.missatgeAlarma);
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        this.clock = Clock.systemDefaultZone();
        inicialitzarTemporitzador();
        actualitzarHora();
    }
}
