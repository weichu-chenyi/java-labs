// 乐器类：保存品牌和价格，提供重载构造方法及演奏方法。
class Instrument {
    private String brand; // 品牌
    private double price; // 价格，单位为元

    // 无参构造方法。
    public Instrument() {
        this("未知", 0);
    }

    // 有参构造方法，与无参构造方法构成重载。
    public Instrument(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    // 设置和获取品牌。
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public String getBrand() {
        return brand;
    }

    // 设置和获取价格。
    public void setPrice(double price) {
        this.price = price;
    }
    public double getPrice() {
        return price;
    }

    public void play() {
        System.out.println("乐器正在演奏");
    }
}

// 钢琴类：继承品牌和价格，增加重量，重写演奏方法。
class Piano extends Instrument {
    private double weight; // 重量，单位为千克

    public Piano(String brand, double price, double weight) {
        super(brand, price);
        this.weight = weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
    public double getWeight() {
        return weight;
    }

    @Override
    public void play() {
        System.out.println("钢琴通过敲击琴键演奏");
    }
}

// 小提琴类：继承品牌和价格，增加重量，重写演奏方法。
class Violin extends Instrument {
    private double weight; // 重量，单位为千克

    public Violin(String brand, double price, double weight) {
        super(brand, price);
        this.weight = weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
    public double getWeight() {
        return weight;
    }

    @Override
    public void play() {
        System.out.println("小提琴通过琴弓拉动琴弦演奏");
    }
}

// 主类：显示乐器属性，通过父类引用调用不同子类的演奏方法。
public class InstrumentDemo {
    public static void main(String[] args) {
        Piano piano = new Piano("珠江", 12000, 220);
        Violin violin = new Violin("红棉", 1500, 0.5);
        System.out.println("钢琴品牌：" + piano.getBrand()
                + "，价格：" + piano.getPrice() + "元，重量："
                + piano.getWeight() + "千克");
        Instrument instrument = piano;
        instrument.play();
        System.out.println("小提琴品牌：" + violin.getBrand()
                + "，价格：" + violin.getPrice() + "元，重量："
                + violin.getWeight() + "千克");
        instrument = violin;
        instrument.play();
    }
}
