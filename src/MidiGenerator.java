import java.util.ArrayList;

import javax.sound.midi.*;

public class MidiGenerator {
    private final ArrayList<Accord> accords = new ArrayList<>();
    private int instrument = 40; // default to violin

    public void addAccord(Accord accord) {
        accords.add(accord);
    }

    public void setInstrument(int instrument) {
        this.instrument = instrument;
    }

    public void generateMidi(String filename) {
        try{
        Sequence sequence = new Sequence(Sequence.PPQ, 240);
        Track track = sequence.createTrack();

        // define the instrument
        ShortMessage sm = new ShortMessage();
        sm.setMessage(ShortMessage.PROGRAM_CHANGE, 0, instrument, 0);
        track.add(new MidiEvent(sm, 0));

        int tick = 0;

        for (Accord a : accords) {

            // Silence
            if (a.getPitches().length == 0) {
                tick += a.getDuration();
                continue;
            }   
            for (int pitch : a.getPitches()) {
                ShortMessage on = new ShortMessage();
                on.setMessage(ShortMessage.NOTE_ON, 0, pitch, a.getVelocity());
                track.add(new MidiEvent(on, tick));
            }

            tick += a.getDuration();

            for (int pitch : a.getPitches()) {
                ShortMessage off = new ShortMessage();
                off.setMessage(ShortMessage.NOTE_OFF, 0, pitch, 0);
                track.add(new MidiEvent(off, tick));
            }
        }
        System.out.println("Sequence length (ticks) = " + sequence.getTickLength());

        MidiSystem.write(sequence, 1, new java.io.File(filename));
    }catch(Exception e){
        e.printStackTrace();
    }
}
}
