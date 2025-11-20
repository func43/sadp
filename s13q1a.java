class Volt {
    private int volts;
    Volt(int v) { volts = v; }
    int getVolts() { return volts; }
}

class Socket {
    Volt getVolt() { return new Volt(120); }
}

interface SocketAdapter {
    Volt get120Volt();
    Volt get12Volt();
    Volt get3Volt();
}

class SocketClassAdapter extends Socket implements SocketAdapter {
    public Volt get120Volt() { return getVolt(); }
    public Volt get12Volt() { return convertVolt(getVolt(), 10); }
    public Volt get3Volt()  { return convertVolt(getVolt(), 40); }

    private Volt convertVolt(Volt v, int div) {
        return new Volt(v.getVolts() / div);
    }
}

public class s13q1 {
    public static void main(String[] args) {
        SocketAdapter adapter = new SocketClassAdapter();
        System.out.println("120V : " + adapter.get120Volt().getVolts());
        System.out.println("12V  : " + adapter.get12Volt().getVolts());
        System.out.println("3V   : " + adapter.get3Volt().getVolts());
    }
}

