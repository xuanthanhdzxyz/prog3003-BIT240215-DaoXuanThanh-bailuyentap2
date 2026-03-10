package baitap;

public class Bai2_ComputerBuilder {
    
    public static class Computer {
        private final String HDD;
        private final String RAM;
        private final boolean isBluetoothEnabled;
        private final boolean isGraphicsCardEnabled;
        
        private Computer(ComputerBuilder builder) {
            this.HDD = builder.HDD;
            this.RAM = builder.RAM;
            this.isBluetoothEnabled = builder.isBluetoothEnabled;
            this.isGraphicsCardEnabled = builder.isGraphicsCardEnabled;
        }
        
        public static class ComputerBuilder {
            private String HDD;
            private String RAM;
            private boolean isBluetoothEnabled = false;
            private boolean isGraphicsCardEnabled = false;
            
            public ComputerBuilder(String hdd, String ram) {
                this.HDD = hdd;
                this.RAM = ram;
            }
            
            public ComputerBuilder setBluetoothEnabled(boolean isBluetoothEnabled) {
                this.isBluetoothEnabled = isBluetoothEnabled;
                return this;
            }
            
            public ComputerBuilder setGraphicsCardEnabled(boolean isGraphicsCardEnabled) {
                this.isGraphicsCardEnabled = isGraphicsCardEnabled;
                return this;
            }
            
            public Computer build() {
                return new Computer(this);
            }
        }
        
        @Override
        public String toString() {
            return "Computer [HDD=" + HDD + ", RAM=" + RAM + 
                   ", Bluetooth=" + (isBluetoothEnabled ? "Co" : "Khong") + 
                   ", Graphics Card=" + (isGraphicsCardEnabled ? "Co" : "Khong") + "]";
        }
    }
    
    public static void main(String[] args) {
       
        Computer computer1 = new Computer.ComputerBuilder("500GB", "8GB")
                .setBluetoothEnabled(true)
                .build();
        
        
        Computer computer2 = new Computer.ComputerBuilder("1TB", "16GB")
                .setGraphicsCardEnabled(true)
                .build();
        
       
        Computer computer3 = new Computer.ComputerBuilder("2TB", "32GB")
                .setBluetoothEnabled(true)
                .setGraphicsCardEnabled(true)
                .build();
        
        System.out.println("May tinh 1: " + computer1);
        System.out.println("May tinh 2: " + computer2);
        System.out.println("May tinh 3: " + computer3);
    }
}