package semester1.practice09;

import java.util.Arrays;
import java.util.Locale;

public class Practice09 {

    public static void main(String[] args) {
        task1();  task2();  task3();  task4();  task5(); task6();  task7();  task8();  task9();  task10(); task11(); task12(); task13(); task14(); task15(); task16(); task17(); task18(); task19(); task20();
        task21(); task22(); task23(); task24(); task25(); task26(); task27(); task28(); task29(); task30(); task31(); task32(); task33(); task34(); task35(); task36(); task37(); task38(); task39(); task40();
    }

    static void task1() {
        System.out.println("Завдання 1");
        ImmutableGeoPoint kyiv = new ImmutableGeoPoint(50.4501, 30.5234);
        ImmutableGeoPoint moved = kyiv.shift(1.5, -0.5);
        ImmutableGeoPoint outOfRange = new ImmutableGeoPoint(120, -300);
        System.out.println("Київ: " + kyiv);
        System.out.println("Після зсуву: " + moved);
        System.out.println("Початкова точка не змінилась: " + kyiv);
        System.out.println("Координати поза межами: " + outOfRange);
    }

    static void task2() {
        System.out.println("Завдання 2");
        double[] external = {10.5, 11.0, 9.8, 10.2};
        LabMeasurement measurement = new LabMeasurement("Тиск у камері", external);
        System.out.println("Спочатку: " + measurement);
        external[0] = 999;
        System.out.println("Після зміни зовнішнього масиву: " + measurement);
        double[] leaked = measurement.getSamples();
        leaked[1] = -500;
        System.out.println("Після зміни масиву з геттера:   " + measurement);
        System.out.println("Зовнішній масив: " + Arrays.toString(external));
        System.out.println("Копія з геттера: " + Arrays.toString(leaked));
    }

    static void task3() {
        System.out.println("Завдання 3");
        CryptoVault vault = new CryptoVault("bc1qxy2kgdygjrsqtzq2n0yrf2493", "apple banana cherry", 1.5);
        System.out.println(vault);
        System.out.println("Відправка 0.5 BTC у заблокованому стані: " + vault.sendBtc(0.5, "bc1recipient"));
        System.out.println("Розблокування хибною фразою: " + vault.unlock("wrong phrase"));
        System.out.println("Розблокування правильною фразою: " + vault.unlock("apple banana cherry"));
        System.out.println("Відправка 0.5 BTC: " + vault.sendBtc(0.5, "bc1recipient"));
        System.out.println("Відправка 5 BTC (недостатньо коштів): " + vault.sendBtc(5, "bc1recipient"));
        vault.lock();
        System.out.println(vault);
    }

    static void task4() {
        System.out.println("Завдання 4");
        ClosedInterval a = new ClosedInterval(2, 8);
        ClosedInterval swapped = new ClosedInterval(10, 4);
        ClosedInterval far = new ClosedInterval(20, 30);
        System.out.println(a);
        System.out.println(swapped);
        System.out.println("[2; 8] перетинається з [4; 10]: " + a.overlaps(swapped));
        System.out.println("[2; 8] перетинається з [20; 30]: " + a.overlaps(far));
        a.resize(50, 40);
        System.out.println("Після resize(50, 40): " + a);
    }

    static void task5() {
        System.out.println("Завдання 5");
        RgbColor orange = new RgbColor(255, 140, 0);
        RgbColor blue = new RgbColor(0, 0, 255);
        RgbColor broken = new RgbColor(300, -20, 128);
        System.out.println("Помаранчевий: " + orange);
        System.out.println("Синій: " + blue);
        System.out.println("Некоректні канали: " + broken);
        System.out.println("Інверсія помаранчевого: " + orange.invert());
        System.out.println("Мікс помаранчевого та синього: " + orange.mixWith(blue));
    }

    static void task6() {
        System.out.println("Завдання 6");
        HighSecuritySafe safe = new HighSecuritySafe(4321, 10000);
        System.out.println("Внесення 500 з правильним PIN: " + safe.putCash(4321, 500));
        System.out.println("Зняття 200 з неправильним PIN: " + safe.takeCash(1111, 200));
        System.out.println("Зняття 200 з неправильним PIN: " + safe.takeCash(2222, 200));
        System.out.println("Зняття 200 з неправильним PIN: " + safe.takeCash(3333, 200));
        System.out.println("Зняття 200 з правильним PIN після блокування: " + safe.takeCash(4321, 200));
        System.out.println(safe);
    }

    static void task7() {
        System.out.println("Завдання 7");
        double[] coeffs = {1, -3, 0, 2};
        EncapsulatedPolynomial polynomial = new EncapsulatedPolynomial(coeffs);
        coeffs[0] = 100;
        System.out.println(polynomial);
        System.out.println("Степінь: " + polynomial.getDegree());
        System.out.println("Коефіцієнт при x^1: " + polynomial.getCoefficient(1));
        System.out.println("Коефіцієнт при x^10: " + polynomial.getCoefficient(10));
        System.out.println("P(2) = " + polynomial.evaluate(2));
        System.out.println(new EncapsulatedPolynomial(new double[]{0, 0, 0}));
    }

    static void task8() {
        System.out.println("Завдання 8");
        String[] allergies = {"Пеніцилін", "Горіхи"};
        MedicalRecord record = new MedicalRecord("MR-001", "Олена Шевченко", 2, true, allergies);
        allergies[0] = "Змінено ззовні";
        System.out.println(record);
        System.out.println("Алергія на пеніцилін: " + record.hasAllergyTo("пеніцилін"));
        System.out.println("Алергія на аспірин: " + record.hasAllergyTo("аспірин"));
        String[] leaked = record.getAllergies();
        leaked[1] = "Змінено через геттер";
        System.out.println(record);
        MedicalRecord rare = new MedicalRecord("MR-002", "Іван Мельник", 4, false, null);
        System.out.println(rare);
    }

    static void task9() {
        System.out.println("Завдання 9");
        CompositeCircle circle = new CompositeCircle(0, 0, 5);
        System.out.println(circle);
        System.out.println("Точка (3; 4) всередині: " + circle.containsPoint(new Point2D(3, 4)));
        System.out.println("Точка (4; 4) всередині: " + circle.containsPoint(new Point2D(4, 4)));
        System.out.println("Точка (0; 6) всередині: " + circle.containsPoint(new Point2D(0, 6)));
    }

    static void task10() {
        System.out.println("Завдання 10");
        Automobile car = new Automobile("Skoda Octavia", "Бензин", 1400);
        car.accelerate(30);
        car.startEngine();
        car.accelerate(60);
        System.out.println(car);
        car.accelerate(-20);
        System.out.println(car);
        car.stopEngine();
        System.out.println(car);
    }

    static void task11() {
        System.out.println("Завдання 11");
        SmartDevice phone = new SmartDevice("Pixel", 4500, 6.1, 90);
        System.out.println(phone);
        phone.watchVideo(60);
        System.out.println("Після 60 хв при яскравості 90%: " + phone);
        phone.setBrightness(40);
        phone.watchVideo(60);
        System.out.println("Після 60 хв при яскравості 40%: " + phone);
        phone.setBrightness(100);
        phone.watchVideo(500);
        System.out.println(phone);
        phone.watchVideo(10);
    }

    static void task12() {
        System.out.println("Завдання 12");
        Point2D start = new Point2D(0, 0);
        Point2D end = new Point2D(6, 8);
        LineSegment segment = new LineSegment(start, end);
        System.out.println(segment);
        System.out.println("Довжина: " + segment.getLength());
        System.out.println("Середина: " + segment.getMidpoint());
        System.out.println("Той самий об'єкт, що передали в конструктор: " + (segment.getStart() == start));
    }

    static void task13() {
        System.out.println("Завдання 13");
        BankAccount familyAccount = new BankAccount("UA21 3223 1300 0002 6007", 5000);
        PlasticCard dadCard = new PlasticCard("4111 1111 1111 1111", "12/28", familyAccount);
        PlasticCard momCard = new PlasticCard("5500 0000 0000 0004", "05/27", familyAccount);
        System.out.println("Тато платить 1200: " + dadCard.payAtTerminal(1200));
        System.out.println("Мама платить 2500: " + momCard.payAtTerminal(2500));
        System.out.println("Тато платить 2000 (не вистачає): " + dadCard.payAtTerminal(2000));
        momCard.block();
        System.out.println("Мама платить 100 із заблокованої картки: " + momCard.payAtTerminal(100));
        System.out.println(familyAccount);
        System.out.println(momCard);
    }

    static void task14() {
        System.out.println("Завдання 14");
        HeroCharacter hero = new HeroCharacter("Arthas", 20);
        WeaponItem sword = new WeaponItem("Меч", 15, 30);
        WeaponItem axe = new WeaponItem("Сокира", 25, 100);
        System.out.println("Без зброї: " + hero.attack());
        hero.equip(sword);
        for (int i = 1; i <= 4; i++) {
            System.out.println("Удар " + i + " мечем: " + hero.attack() + " | " + hero);
        }
        hero.equip(axe);
        System.out.println("Удар сокирою: " + hero.attack());
        hero.unequip();
        System.out.println("Після unequip: " + hero.attack());
    }

    static void task15() {
        System.out.println("Завдання 15");
        ParcelOrder order = new ParcelOrder("ORD-77", 2.5, new DeliveryAddress("Київ", "Хрещатик", 12));
        System.out.println(order);
        System.out.println("Зміна адреси до відправки: "
                + order.changeDestination(new DeliveryAddress("Львів", "Городоцька", 5)));
        order.markAsShipped();
        System.out.println("Зміна адреси після відправки: "
                + order.changeDestination(new DeliveryAddress("Одеса", "Дерибасівська", 1)));
        System.out.println(order);
    }

    static void task16() {
        System.out.println("Завдання 16");
        ClimateController controller = new ClimateController(17.0, 21.0, 2.5);
        controller.regulate();
        System.out.println("Холодно: " + controller);
        controller.measure(20.8);
        controller.regulate();
        System.out.println("Майже тепло (в межах гістерезису): " + controller);
        controller.measure(21.3);
        controller.regulate();
        System.out.println("Тепло: " + controller);
    }

    static void task17() {
        System.out.println("Завдання 17");
        Polyline polyline = new Polyline(5);
        polyline.addVertex(0, 0);
        polyline.addVertex(4, 0);
        polyline.addVertex(4, 3);
        System.out.println(polyline);
        System.out.println("Довжина ламаної: " + polyline.getTotalLength());
        System.out.println("Периметр із замиканням: " + polyline.getClosedPerimeter());
    }

    static void task18() {
        System.out.println("Завдання 18");
        ShoppingOrder order = new ShoppingOrder(10);
        order.addItem("Ноутбук", 28000, 1);
        order.addItem("Мишка", 650.5, 2);
        order.addItem("Мишка", 650.5, 1);
        order.addItem("Килимок", 199, 1);
        System.out.println(order);
    }

    static void task19() {
        System.out.println("Завдання 19");
        Bookshelf shelf = new Bookshelf("Фантастика", 3);
        System.out.println("Найдовша книга на порожній полиці: " + shelf.findLongestBook());
        System.out.println(shelf.putBook(new BookItem("Дюна", "Френк Герберт", 612)));
        System.out.println(shelf.putBook(new BookItem("Соляріс", "Станіслав Лем", 224)));
        System.out.println(shelf.putBook(null));
        System.out.println(shelf.putBook(new BookItem("Нейромант", "Вільям Гібсон", 271)));
        System.out.println("Ще одна книга (немає місця): " + shelf.putBook(new BookItem("Зайва", "Автор", 100)));
        System.out.println(shelf);
        System.out.println("Найдовша книга: " + shelf.findLongestBook());
        System.out.println("Сторінок на полиці: " + shelf.getTotalPagesOnShelf());
    }

    static void task20() {
        System.out.println("Завдання 20");
        Playlist playlist = new Playlist("Ранкова дорога", 5);
        playlist.addTrack(new AudioTrack("Shape of You", "Ed Sheeran", 234));
        playlist.addTrack(new AudioTrack("Believer", "Imagine Dragons", 204));
        playlist.addTrack(new AudioTrack("Bohemian Rhapsody", "Queen", 355));
        System.out.println(playlist);
    }

    static void task21() {
        System.out.println("Завдання 21");
        DataCenterCluster cluster = new DataCenterCluster("Київ-1", 4);
        cluster.addNode(new ServerNode("10.0.0.1", 32, 30, true));
        cluster.addNode(new ServerNode("10.0.0.2", 64, 10, false));
        cluster.addNode(new ServerNode("10.0.0.3", 64, 40, true));
        System.out.println("Контейнер на 16 ГБ: " + cluster.deployContainer(16));
        System.out.println("Контейнер на 16 ГБ: " + cluster.deployContainer(16));
        System.out.println("Контейнер на 16 ГБ: " + cluster.deployContainer(16));
        System.out.println(cluster);
    }

    static void task22() {
        System.out.println("Завдання 22");
        UniversityCourse course = new UniversityCourse("Програмування на Java", 5);
        course.addModule(new CourseModule("Основи мови", 20, 30, 30));
        course.addModule(new CourseModule("ООП", 30, 40, 40));
        System.out.println(course);
        course.addModule(new CourseModule("Колекції", 10, 10, 30));
        System.out.println(course);
    }

    static void task23() {
        System.out.println("Завдання 23");
        PassengerTrain train = new PassengerTrain("Київ - Львів", 3);
        train.attachCarriage(new TrainCarriage(1, "Купе", 36));
        train.attachCarriage(new TrainCarriage(2, "Плацкарт", 54));
        train.attachCarriage(new TrainCarriage(3, "Інтерсіті", 60));
        System.out.println("Бронювання 4 місць у вагоні 2: " + train.bookTicketsInCarriage(2, 4));
        System.out.println("Бронювання 40 місць у вагоні 1: " + train.bookTicketsInCarriage(1, 40));
        System.out.println("Бронювання у неіснуючому вагоні 9: " + train.bookTicketsInCarriage(9, 1));
        System.out.println(train);
    }

    static void task24() {
        System.out.println("Завдання 24");
        EquationSystem system = new EquationSystem(3);
        system.addEquation(1, 1, 5);
        system.addEquation(1, -1, 1);
        System.out.println(system);
        System.out.println("Розв'язок (3; 2): " + system.checkSolution(3, 2));
        System.out.println("Розв'язок (2; 3): " + system.checkSolution(2, 3));
    }

    static void task25() {
        System.out.println("Завдання 25");
        AbstractShape circle = new CircleShape("Червоний", 3);
        AbstractShape rectangle = new RectangleShape("Синій", 4, 5);
        AbstractShape unnamed = new CircleShape(null, -2);
        System.out.println(circle);
        System.out.println(rectangle);
        System.out.println(unnamed);
    }

    static void task26() {
        System.out.println("Завдання 26");
        AbstractPowerPlant solar = new SolarPowerPlant("Сонячна ферма", 100, 0.65);
        AbstractPowerPlant windy = new WindPowerPlant("Вітряки Херсон", 50, 9);
        AbstractPowerPlant calm = new WindPowerPlant("Вітряки Одеса", 50, 2);
        AbstractPowerPlant storm = new WindPowerPlant("Вітряки Карпати", 50, 30);
        AbstractPowerPlant[] plants = {solar, windy, calm, storm};
        for (int i = 0; i < plants.length; i++) {
            System.out.printf(java.util.Locale.US, "%s, прибуток за добу при тарифі 2000 грн/МВт·год: %.2f грн%n",
                    plants[i], plants[i].calculateDailyProfit(2000));
        }
    }

    static void task27() {
        System.out.println("Завдання 27");
        AbstractEmployee salaried = new SalariedEmployee(1, "Олена", 0.195, 40000, 5000);
        AbstractEmployee hourly = new HourlyContractor(2, "Дмитро", 0.195, 150, 300);
        AbstractEmployee overtime = new HourlyContractor(3, "Ірина", 0.195, 180, 300);
        System.out.println(salaried);
        System.out.println(hourly);
        System.out.println(overtime);
    }

    static void task28() {
        System.out.println("Завдання 28");
        AbstractSequence harmonic = new HarmonicSequence();
        AbstractSequence squares = new SquareNumbersSequence();
        System.out.println(harmonic);
        System.out.println(squares);
        System.out.println("Сума перших 100 членів гармонічного ряду: " + harmonic.sumFirstN(100));
    }

    static void task29() {
        System.out.println("Завдання 29");
        AbstractTransaction small = new DomesticTransfer("TX-1", 500);
        AbstractTransaction big = new DomesticTransfer("TX-2", 10000);
        AbstractTransaction crypto = new CryptoTransfer("TX-3", 2500, 35);
        System.out.println(small);
        System.out.println(big);
        System.out.println(crypto);
    }

    static void task30() {
        System.out.println("Завдання 30");
        Solid3D steelBall = new Sphere3D("Сталь", 7850, 0.1);
        Solid3D goldCylinder = new Cylinder3D("Золото", 19320, 0.05, 0.2);
        System.out.println(steelBall);
        System.out.println(goldCylinder);
    }

    static void task31() {
        System.out.println("Завдання 31");
        PressureSensor pressure = new PressureSensor("Котельня", 1.0, 6.0, 4.5, 1.02);
        RadiationSensor radiation = new RadiationSensor("Реакторний зал", 0.0, 0.3, 0.12);
        System.out.println(pressure);
        System.out.println(radiation);
        pressure.setRawReading(7.2);
        radiation.setMicroSvPerHour(1.8);
        System.out.println(pressure);
        System.out.println(radiation);
    }

    static void task32() {
        System.out.println("Завдання 32");
        AbstractCompressor zip = new ZipCompressor();
        AbstractCompressor lzma = new UltraLzmaCompressor();
        int[] sizes = {100, 10000, 1000000};
        for (int i = 0; i < sizes.length; i++) {
            System.out.printf(java.util.Locale.US, "Файл %d байт: %s -> %d байт (%.1f%%), %s -> %d байт (%.1f%%)%n",
                    sizes[i],
                    zip.getAlgorithmName(), zip.estimateCompressedSize(sizes[i]), zip.getCompressionRatio(sizes[i]),
                    lzma.getAlgorithmName(), lzma.estimateCompressedSize(sizes[i]), lzma.getCompressionRatio(sizes[i]));
        }
    }

    static void task33() {
        System.out.println("Завдання 33");
        DesktopPC pc = new DesktopPC(650, 5);
        pc.installPart(new ProcessorPart("Ryzen 7 7700", 11000, 8, 105));
        pc.installPart(new VideoCardPart("RTX 4070", 28000, 12, 200));
        System.out.println(pc);
        DesktopPC weakPsu = new DesktopPC(350, 5);
        weakPsu.installPart(new ProcessorPart("Ryzen 7 7700", 11000, 8, 105));
        weakPsu.installPart(new VideoCardPart("RTX 4070", 28000, 12, 200));
        System.out.println(weakPsu);
    }

    static void task34() {
        System.out.println("Завдання 34");
        Spacecraft ship = new Spacecraft("Ікар-1", 12.5, 4);
        ship.installThruster(new ChemicalThruster("CH-1", 80, 25, 100));
        ship.installThruster(new ChemicalThruster("CH-2", 80, 25, 50));
        ship.installThruster(new IonThruster("ION-1", 0.5, 0.002));
        System.out.println(ship);
    }

    static void task35() {
        System.out.println("Завдання 35");
        LandPlot plot = new LandPlot(1000, 5);
        System.out.println("Будинок 20x15: " + plot.addStructure(new RectangleShape("Сірий", 20, 15)));
        System.out.println("Клумба r=5: " + plot.addStructure(new CircleShape("Зелений", 5)));
        System.out.println("Гараж 30x10: " + plot.addStructure(new RectangleShape("Білий", 30, 10)));
        System.out.println("Склад 25x10: " + plot.addStructure(new RectangleShape("Коричневий", 25, 10)));
        System.out.println(plot);
    }

    static void task36() {
        System.out.println("Завдання 36");
        InvestmentPortfolio portfolio = new InvestmentPortfolio("Андрій", 5);
        portfolio.addAsset(new GovernmentBond("ОВДП-2027", 100000, 15.5));
        portfolio.addAsset(new DividendStock("AAPL", 50000, 8, 1.5));
        portfolio.addAsset(new DividendStock("KO", 30000, 4, 3.1));
        System.out.println(portfolio);
    }

    static void task37() {
        System.out.println("Завдання 37");
        RaidParty party = new RaidParty("Вартові Світанку", 5);
        party.addMember(new ArcaneMage("Мерлін", 400, 120, 90));
        party.addMember(new ArcaneMage("Джайна", 380, 110, 100));
        System.out.println(party);
        System.out.println("Готові до рейду складності 800 без танка: " + party.isReadyForRaid(800));
        party.addMember(new TankWarrior("Утер", 1500, 80));
        System.out.println(party);
        System.out.println("Готові до рейду складності 800: " + party.isReadyForRaid(800));
        System.out.println("Готові до рейду складності 3000: " + party.isReadyForRaid(3000));
    }

    static void task38() {
        System.out.println("Завдання 38");
        SmartLab lab = new SmartLab(5);
        PressureSensor pressure = new PressureSensor("Автоклав", 1.0, 6.0, 4.0, 1.0);
        RadiationSensor radiation = new RadiationSensor("Склад ізотопів", 0.0, 0.3, 0.1);
        lab.addSensor(pressure);
        lab.addSensor(radiation);
        System.out.println("Перевірка 1:");
        lab.runDiagnostics();
        System.out.println(lab);
        radiation.setMicroSvPerHour(2.4);
        System.out.println("Перевірка 2:");
        lab.runDiagnostics();
        System.out.println(lab);
    }

    static void task39() {
        System.out.println("Завдання 39");
        SignalProcessor processor = new SignalProcessor(3);
        processor.addFilter(new AmplifierFilter(2.5));
        processor.addFilter(new ClippingFilter(4.0));
        System.out.println(processor);
        double[] signal = {0.5, 1.0, 2.0, -3.0, 0.0, -0.8};
        double[] result = processor.process(signal);
        System.out.println("Вхідний сигнал:  " + Arrays.toString(signal));
        System.out.println("Після конвеєра: " + Arrays.toString(result));
        System.out.println("Вхідний масив не змінився: " + Arrays.toString(signal));
    }

    static void task40() {
        System.out.println("Завдання 40");
        System.out.println("Усі класи практичної №9 компілюються та виводять результат.");
        System.out.println("Далі виконайте у терміналі в корені проєкту:");
        System.out.println("git status");
        System.out.println("git add src/main/java/semester1/practice09/");
        System.out.println("git commit -m \"feat(practice09): complete 40 tasks on encapsulation, composition and abstract classes\"");
        System.out.println("git push origin main");
    }
}

abstract class AbstractAsset {
    private final String ticker;
    protected double investedAmount;

    public AbstractAsset(String ticker, double investedAmount) {
        this.ticker = ticker;
        this.investedAmount = Math.max(0.0, investedAmount);
    }

    public double getInvestedAmount() {
        return investedAmount;
    }

    public abstract double calculateAnnualReturn();

    @Override
    public String toString() {
        return String.format(Locale.US, "%s{%s, вкладено=%.2f, річний дохід=%.2f}",
                getClass().getSimpleName(), ticker, investedAmount, calculateAnnualReturn());
    }
}

abstract class AbstractCompressor {
    private final String algorithmName;

    public AbstractCompressor(String algorithmName) {
        this.algorithmName = algorithmName;
    }

    public abstract int estimateCompressedSize(int originalSizeBytes);

    public double getCompressionRatio(int originalSizeBytes) {
        if (originalSizeBytes <= 0) {
            return 0.0;
        }
        int compressed = estimateCompressedSize(originalSizeBytes);
        return (1.0 - (double) compressed / originalSizeBytes) * 100;
    }

    public String getAlgorithmName() {
        return algorithmName;
    }
}

abstract class AbstractEmployee {
    private final int id;
    private final String name;
    protected double taxRate;

    public AbstractEmployee(int id, String name, double taxRate) {
        this.id = id;
        this.name = name;
        this.taxRate = Math.max(0.0, Math.min(1.0, taxRate));
    }

    public abstract double calculateGrossSalary();

    public final double calculateNetSalary() {
        return calculateGrossSalary() * (1.0 - taxRate);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s{id=%d, name='%s', брутто=%.2f, нетто=%.2f}",
                getClass().getSimpleName(), id, name, calculateGrossSalary(), calculateNetSalary());
    }
}

abstract class AbstractFilter {
    private final String filterName;

    public AbstractFilter(String filterName) {
        this.filterName = filterName;
    }

    public abstract double processSample(double x);

    @Override
    public String toString() {
        return filterName;
    }
}

abstract class AbstractHeroUnit {
    private final String name;
    protected int hp;

    public AbstractHeroUnit(String name, int hp) {
        this.name = name;
        this.hp = Math.max(1, hp);
    }

    public abstract int getCombatPower();

    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + " " + name + " (HP " + hp + ", сила бою " + getCombatPower() + ")";
    }
}

abstract class AbstractPcPart {
    private final String model;
    private final double priceUah;

    public AbstractPcPart(String model, double priceUah) {
        this.model = model;
        this.priceUah = Math.max(0.0, priceUah);
    }

    public double getPriceUah() {
        return priceUah;
    }

    public abstract int getPowerConsumptionWatts();

    @Override
    public String toString() {
        return String.format(Locale.US, "%s{%s, %.2f грн, %d Вт}",
                getClass().getSimpleName(), model, priceUah, getPowerConsumptionWatts());
    }
}

abstract class AbstractPowerPlant {
    private final String stationName;
    protected double baseCapacityMw;

    public AbstractPowerPlant(String stationName, double baseCapacityMw) {
        this.stationName = stationName;
        this.baseCapacityMw = Math.max(0.0, baseCapacityMw);
    }

    public abstract double generateMegawatts();

    public double calculateDailyProfit(double tariffPerMwh) {
        return generateMegawatts() * 24 * tariffPerMwh;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s{'%s', потужність=%.2f МВт}",
                getClass().getSimpleName(), stationName, generateMegawatts());
    }
}

abstract class AbstractSensor {
    private final String location;
    private final double minSafe;
    private final double maxSafe;

    public AbstractSensor(String location, double minSafe, double maxSafe) {
        this.location = location;
        this.minSafe = Math.min(minSafe, maxSafe);
        this.maxSafe = Math.max(minSafe, maxSafe);
    }

    public abstract double readValue();

    public abstract String getUnit();

    public final boolean isAlarmTriggered() {
        double value = readValue();
        return value < minSafe || value > maxSafe;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s{%s: %.2f %s, норма [%.2f; %.2f], тривога=%b}",
                getClass().getSimpleName(), location, readValue(), getUnit(), minSafe, maxSafe, isAlarmTriggered());
    }
}

abstract class AbstractSequence {
    private final String title;

    public AbstractSequence(String title) {
        this.title = title;
    }

    public abstract double getTerm(int index);

    public double sumFirstN(int n) {
        double sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += getTerm(i);
        }
        return sum;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s: a1=%.4f, a2=%.4f, a3=%.4f, сума перших 10 = %.4f",
                title, getTerm(1), getTerm(2), getTerm(3), sumFirstN(10));
    }
}

abstract class AbstractShape {
    private String color;

    public AbstractShape(String color) {
        this.color = (color == null || color.isBlank()) ? "Білий" : color;
    }

    public String getColor() {
        return color;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    @Override
    public String toString() {
        return String.format(Locale.US, "%s[color='%s', S=%.2f, P=%.2f]",
                getClass().getSimpleName(), color, getArea(), getPerimeter());
    }
}

abstract class AbstractThruster {
    private final String thrusterId;

    public AbstractThruster(String thrusterId) {
        this.thrusterId = thrusterId;
    }

    public abstract double getThrustKn();

    public abstract double getFuelBurnRate();

    @Override
    public String toString() {
        return String.format(Locale.US, "%s{%s, тяга=%.2f кН, витрата палива=%.3f кг/с}",
                getClass().getSimpleName(), thrusterId, getThrustKn(), getFuelBurnRate());
    }
}

abstract class AbstractTransaction {
    private final String txId;
    protected final double amount;

    public AbstractTransaction(String txId, double amount) {
        this.txId = txId;
        this.amount = Math.max(0.0, amount);
    }

    public abstract double calculateCommission();

    public final double getTotalDebit() {
        return amount + calculateCommission();
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s{id='%s', сума=%.2f, комісія=%.2f, до списання=%.2f}",
                getClass().getSimpleName(), txId, amount, calculateCommission(), getTotalDebit());
    }
}

class AmplifierFilter extends AbstractFilter {
    private final double gain;

    public AmplifierFilter(double gain) {
        super("Підсилювач x" + gain);
        this.gain = gain;
    }

    @Override
    public double processSample(double x) {
        return x * gain;
    }
}

class ArcaneMage extends AbstractHeroUnit {
    private final int intelligence;
    private final int spellPower;

    public ArcaneMage(String name, int hp, int intelligence, int spellPower) {
        super(name, hp);
        this.intelligence = Math.max(0, intelligence);
        this.spellPower = Math.max(0, spellPower);
    }

    @Override
    public int getCombatPower() {
        return intelligence * 3 + spellPower * 4;
    }

    @Override
    public String getRole() {
        return "Mage";
    }
}

class AudioTrack {
    private final String title;
    private final String artist;
    private final int durationSeconds;

    public AudioTrack(String title, String artist, int durationSeconds) {
        this.title = title;
        this.artist = artist;
        this.durationSeconds = Math.max(0, durationSeconds);
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public String formatDuration() {
        return String.format("%02d:%02d", durationSeconds / 60, durationSeconds % 60);
    }

    @Override
    public String toString() {
        return artist + " - " + title + " [" + formatDuration() + "]";
    }
}

class Automobile {
    private final String model;
    private double speed;
    private final Engine engine;

    public Automobile(String model, String fuelType, int volumeCc) {
        this.model = model;
        this.speed = 0;
        this.engine = new Engine(fuelType, volumeCc);
    }

    public void startEngine() {
        engine.start();
    }

    public void stopEngine() {
        speed = 0;
        engine.stop();
    }

    public void accelerate(double deltaSpeed) {
        if (!engine.isStarted()) {
            System.out.println(model + ": спершу заведіть двигун!");
            return;
        }
        speed = Math.max(0.0, speed + deltaSpeed);
        engine.setRpm((int) (800 + speed * 40));
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Automobile{model='%s', speed=%.1f км/год, %s}", model, speed, engine);
    }
}

class BankAccount {
    private final String iban;
    private double balance;

    public BankAccount(String iban, double balance) {
        this.iban = iban;
        this.balance = Math.max(0.0, balance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "BankAccount{iban='%s', balance=%.2f}", iban, balance);
    }
}

class Battery {
    private final int capacityMah;
    private int chargePercent;

    public Battery(int capacityMah, int chargePercent) {
        this.capacityMah = Math.max(0, capacityMah);
        this.chargePercent = Math.max(0, Math.min(100, chargePercent));
    }

    public void drain(int percent) {
        if (percent > 0) {
            chargePercent = Math.max(0, chargePercent - percent);
        }
    }

    public void charge(int percent) {
        if (percent > 0) {
            chargePercent = Math.min(100, chargePercent + percent);
        }
    }

    public int getChargePercent() {
        return chargePercent;
    }

    @Override
    public String toString() {
        return "Battery[" + capacityMah + " mAh, " + chargePercent + "%]";
    }
}

class BookItem {
    private final String title;
    private final String author;
    private final int pages;

    public BookItem(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = Math.max(1, pages);
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return "\"" + title + "\", " + author + ", " + pages + " стор.";
    }
}

class Bookshelf {
    private final String genre;
    private final BookItem[] books;
    private int bookCount;

    public Bookshelf(String genre, int capacity) {
        this.genre = genre;
        this.books = new BookItem[Math.max(1, capacity)];
        this.bookCount = 0;
    }

    public boolean putBook(BookItem book) {
        if (book == null || bookCount >= books.length) {
            return false;
        }
        books[bookCount] = book;
        bookCount++;
        return true;
    }

    public BookItem findLongestBook() {
        if (bookCount == 0) {
            return null;
        }
        BookItem longest = books[0];
        for (int i = 1; i < bookCount; i++) {
            if (books[i].getPages() > longest.getPages()) {
                longest = books[i];
            }
        }
        return longest;
    }

    public int getTotalPagesOnShelf() {
        int total = 0;
        for (int i = 0; i < bookCount; i++) {
            total += books[i].getPages();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Bookshelf{жанр='" + genre + "', книг: " + bookCount + "/" + books.length + "}";
    }
}

class ChemicalThruster extends AbstractThruster {
    private final double maxThrustKn;
    private final double maxBurnRate;
    private final int throttlePercent;

    public ChemicalThruster(String thrusterId, double maxThrustKn, double maxBurnRate, int throttlePercent) {
        super(thrusterId);
        this.maxThrustKn = Math.max(0.0, maxThrustKn);
        this.maxBurnRate = Math.max(0.0, maxBurnRate);
        this.throttlePercent = Math.max(0, Math.min(100, throttlePercent));
    }

    @Override
    public double getThrustKn() {
        return maxThrustKn * throttlePercent / 100.0;
    }

    @Override
    public double getFuelBurnRate() {
        return maxBurnRate * throttlePercent / 100.0;
    }
}

class CircleShape extends AbstractShape {
    private final double radius;

    public CircleShape(String color, double radius) {
        super(color);
        this.radius = radius > 0 ? radius : 1.0;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

class ClimateController {
    private final TemperatureSensor sensor;
    private final HeatingUnit heatingUnit;
    private double targetTemp;

    public ClimateController(double initialTemp, double targetTemp, double heaterPowerKw) {
        this.sensor = new TemperatureSensor(initialTemp);
        this.heatingUnit = new HeatingUnit(heaterPowerKw);
        this.targetTemp = targetTemp;
    }

    public void measure(double newTemp) {
        sensor.measure(newTemp);
    }

    public void regulate() {
        double current = sensor.getCurrentTemp();
        if (current < targetTemp - 0.5) {
            heatingUnit.turnOn();
        } else if (current >= targetTemp) {
            heatingUnit.turnOff();
        }
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ClimateController{target=%.1f °C, %s, %s}", targetTemp, sensor, heatingUnit);
    }
}

class ClippingFilter extends AbstractFilter {
    private final double threshold;

    public ClippingFilter(double threshold) {
        super("Обмежувач +-" + Math.abs(threshold));
        this.threshold = Math.abs(threshold);
    }

    @Override
    public double processSample(double x) {
        return Math.max(-threshold, Math.min(threshold, x));
    }
}

class ClosedInterval {
    private double start;
    private double end;

    public ClosedInterval(double start, double end) {
        resize(start, end);
    }

    public void resize(double newStart, double newEnd) {
        if (newStart > newEnd) {
            this.start = newEnd;
            this.end = newStart;
        } else {
            this.start = newStart;
            this.end = newEnd;
        }
    }

    public double getLength() {
        return end - start;
    }

    public double getMidpoint() {
        return (start + end) / 2;
    }

    public boolean overlaps(ClosedInterval other) {
        return this.start <= other.end && other.start <= this.end;
    }

    @Override
    public String toString() {
        return "[" + start + "; " + end + "] (центр: " + getMidpoint() + ", довжина: " + getLength() + ")";
    }
}

class CompositeCircle {
    private double radius;
    private final Point2D center;

    public CompositeCircle(double centerX, double centerY, double radius) {
        this.center = new Point2D(centerX, centerY);
        if (radius > 0) {
            this.radius = radius;
        } else {
            this.radius = 1.0;
        }
    }

    public boolean containsPoint(Point2D p) {
        return center.distanceTo(p) <= radius;
    }

    @Override
    public String toString() {
        return "CompositeCircle{center=" + center + ", radius=" + radius + "}";
    }
}

class CourseModule {
    private final String topic;
    private final int lectureHours;
    private final int practiceHours;
    private double maxScore;

    public CourseModule(String topic, int lectureHours, int practiceHours, double maxScore) {
        this.topic = topic;
        this.lectureHours = Math.max(0, lectureHours);
        this.practiceHours = Math.max(0, practiceHours);
        this.maxScore = Math.max(0.0, maxScore);
    }

    public int getTotalHours() {
        return lectureHours + practiceHours;
    }

    public double getMaxScore() {
        return maxScore;
    }

    @Override
    public String toString() {
        return topic + " (" + lectureHours + " лек. + " + practiceHours + " практ., макс. " + maxScore + " балів)";
    }
}

class CryptoTransfer extends AbstractTransaction {
    private final double networkGasFee;

    public CryptoTransfer(String txId, double amount, double networkGasFee) {
        super(txId, amount);
        this.networkGasFee = Math.max(0.0, networkGasFee);
    }

    @Override
    public double calculateCommission() {
        return networkGasFee;
    }
}

class CryptoVault {
    private final String walletAddress;
    private String secretRecoveryPhrase;
    private double btcBalance;
    private boolean locked;

    public CryptoVault(String walletAddress, String secretRecoveryPhrase, double btcBalance) {
        this.walletAddress = walletAddress;
        this.secretRecoveryPhrase = secretRecoveryPhrase;
        this.btcBalance = Math.max(0.0, btcBalance);
        this.locked = true;
    }

    public boolean unlock(String phrase) {
        if (secretRecoveryPhrase.equals(phrase)) {
            locked = false;
            return true;
        }
        return false;
    }

    public void lock() {
        locked = true;
    }

    public void receiveBtc(double amount) {
        if (amount > 0) {
            btcBalance += amount;
        }
    }

    public boolean sendBtc(double amount, String destination) {
        if (locked || amount <= 0 || btcBalance < amount) {
            return false;
        }
        if (destination == null || destination.isBlank()) {
            return false;
        }
        btcBalance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "CryptoVault{address='%s', locked=%b, balance=%.4f BTC}",
                walletAddress, locked, btcBalance);
    }
}

class Cylinder3D extends Solid3D {
    private final double radius;
    private final double height;

    public Cylinder3D(String materialName, double densityKgPerM3, double radius, double height) {
        super(materialName, densityKgPerM3);
        this.radius = radius > 0 ? radius : 1.0;
        this.height = height > 0 ? height : 1.0;
    }

    @Override
    public double getVolume() {
        return Math.PI * radius * radius * height;
    }

    @Override
    public double getSurfaceArea() {
        return 2 * Math.PI * radius * (radius + height);
    }
}

class DataCenterCluster {
    private final String clusterLocation;
    private final ServerNode[] nodes;
    private int nodeCount;

    public DataCenterCluster(String clusterLocation, int capacity) {
        this.clusterLocation = clusterLocation;
        this.nodes = new ServerNode[Math.max(1, capacity)];
        this.nodeCount = 0;
    }

    public boolean addNode(ServerNode node) {
        if (node == null || nodeCount >= nodes.length) {
            return false;
        }
        nodes[nodeCount] = node;
        nodeCount++;
        return true;
    }

    public boolean deployContainer(int requiredRamGb) {
        for (int i = 0; i < nodeCount; i++) {
            if (nodes[i].isOnline() && nodes[i].getFreeRamGb() >= requiredRamGb) {
                return nodes[i].reserveRam(requiredRamGb);
            }
        }
        return false;
    }

    @Override
    public String toString() {
        String result = "Кластер " + clusterLocation + ":";
        for (int i = 0; i < nodeCount; i++) {
            result += "\n  " + nodes[i];
        }
        return result;
    }
}

class DeliveryAddress {
    private final String city;
    private final String street;
    private final int postOfficeNumber;

    public DeliveryAddress(String city, String street, int postOfficeNumber) {
        this.city = (city == null || city.isBlank()) ? "Невідомо" : city;
        this.street = (street == null || street.isBlank()) ? "Невідомо" : street;
        this.postOfficeNumber = Math.max(1, postOfficeNumber);
    }

    public boolean isValid() {
        return !city.equals("Невідомо") && !street.equals("Невідомо");
    }

    @Override
    public String toString() {
        return city + ", " + street + ", відділення №" + postOfficeNumber;
    }
}

class DesktopPC {
    private final int psuMaxWatts;
    private final AbstractPcPart[] parts;
    private int partCount;

    public DesktopPC(int psuMaxWatts, int partsCapacity) {
        this.psuMaxWatts = Math.max(0, psuMaxWatts);
        this.parts = new AbstractPcPart[Math.max(1, partsCapacity)];
        this.partCount = 0;
    }

    public boolean installPart(AbstractPcPart part) {
        if (part == null || partCount >= parts.length) {
            return false;
        }
        parts[partCount] = part;
        partCount++;
        return true;
    }

    public int getTotalPowerWatts() {
        int total = 0;
        for (int i = 0; i < partCount; i++) {
            total += parts[i].getPowerConsumptionWatts();
        }
        return total;
    }

    public double getTotalPrice() {
        double total = 0;
        for (int i = 0; i < partCount; i++) {
            total += parts[i].getPriceUah();
        }
        return total;
    }

    public boolean isPowerSufficient() {
        return getTotalPowerWatts() * 1.2 <= psuMaxWatts;
    }

    @Override
    public String toString() {
        String result = "DesktopPC{БЖ=" + psuMaxWatts + " Вт, споживання=" + getTotalPowerWatts() + " Вт, стабільна робота: "
                + isPowerSufficient() + String.format(Locale.US, ", ціна=%.2f грн}", getTotalPrice());
        for (int i = 0; i < partCount; i++) {
            result += "\n  " + parts[i];
        }
        return result;
    }
}

class Display {
    private final double diagonalInches;
    private int brightnessPercent;

    public Display(double diagonalInches, int brightnessPercent) {
        this.diagonalInches = diagonalInches;
        setBrightnessPercent(brightnessPercent);
    }

    public void setBrightnessPercent(int brightnessPercent) {
        this.brightnessPercent = Math.max(10, Math.min(100, brightnessPercent));
    }

    public int getBrightnessPercent() {
        return brightnessPercent;
    }

    @Override
    public String toString() {
        return "Display[" + diagonalInches + "\", яскравість " + brightnessPercent + "%]";
    }
}

class DividendStock extends AbstractAsset {
    private static final double DIVIDEND_TAX = 0.195;

    private final double expectedGrowthPercent;
    private final double dividendYieldPercent;

    public DividendStock(String ticker, double investedAmount, double expectedGrowthPercent, double dividendYieldPercent) {
        super(ticker, investedAmount);
        this.expectedGrowthPercent = expectedGrowthPercent;
        this.dividendYieldPercent = dividendYieldPercent;
    }

    @Override
    public double calculateAnnualReturn() {
        double growth = investedAmount * expectedGrowthPercent / 100;
        double dividends = investedAmount * dividendYieldPercent / 100 * (1 - DIVIDEND_TAX);
        return growth + dividends;
    }
}

class DomesticTransfer extends AbstractTransaction {

    public DomesticTransfer(String txId, double amount) {
        super(txId, amount);
    }

    @Override
    public double calculateCommission() {
        return Math.max(5.0, amount * 0.005);
    }
}

class EmergencySiren {
    private boolean sounding;

    public EmergencySiren() {
        this.sounding = false;
    }

    public void activate() {
        sounding = true;
    }

    public void deactivate() {
        sounding = false;
    }

    public boolean isSounding() {
        return sounding;
    }

    @Override
    public String toString() {
        return "EmergencySiren{" + (sounding ? "ВИЄ!" : "тиша") + "}";
    }
}

class EncapsulatedPolynomial {
    private final double[] coeffs;

    public EncapsulatedPolynomial(double[] coeffs) {
        if (coeffs == null || coeffs.length == 0) {
            this.coeffs = new double[]{0.0};
        } else {
            int length = coeffs.length;
            while (length > 1 && coeffs[length - 1] == 0.0) {
                length--;
            }
            this.coeffs = Arrays.copyOf(coeffs, length);
        }
    }

    public int getDegree() {
        return coeffs.length - 1;
    }

    public double getCoefficient(int power) {
        if (power < 0 || power >= coeffs.length) {
            return 0.0;
        }
        return coeffs[power];
    }

    public double evaluate(double x) {
        double result = 0;
        for (int i = coeffs.length - 1; i >= 0; i--) {
            result = result * x + coeffs[i];
        }
        return result;
    }

    private static String formatNumber(double value) {
        if (value == Math.rint(value)) {
            return String.valueOf((long) value);
        }
        return String.format(Locale.US, "%.2f", value);
    }

    @Override
        public String toString() {
        String result = "";
        for (int power = coeffs.length - 1; power >= 0; power--) {
            double c = coeffs[power];
            if (c == 0.0) {
                continue;
            }
            double absValue = Math.abs(c);
            if (result.isEmpty()) {
                if (c < 0) {
                    result += "-";
                }
            } else {
                result += c < 0 ? " - " : " + ";
            }
            if (power == 0 || absValue != 1.0) {
                result += formatNumber(absValue);
            }
            if (power >= 1) {
                result += "x";
            }
            if (power >= 2) {
                result += "^" + power;
            }
        }
        if (result.isEmpty()) {
            result = "0";
        }
        return "P(x) = " + result;
    }
}

class Engine {
    private final String fuelType;
    private final int volumeCc;
    private int rpm;
    private boolean started;

    public Engine(String fuelType, int volumeCc) {
        this.fuelType = fuelType;
        this.volumeCc = Math.max(500, volumeCc);
        this.rpm = 0;
        this.started = false;
    }

    public void start() {
        started = true;
        rpm = 800;
    }

    public void stop() {
        started = false;
        rpm = 0;
    }

    public void setRpm(int rpm) {
        if (started) {
            this.rpm = Math.max(0, Math.min(7000, rpm));
        }
    }

    public boolean isStarted() {
        return started;
    }

    @Override
    public String toString() {
        return String.format("Engine[%s, %d cc, rpm=%d, started=%b]", fuelType, volumeCc, rpm, started);
    }
}

class EquationSystem {
    private final LinearEquation[] equations;
    private int count;

    public EquationSystem(int capacity) {
        this.equations = new LinearEquation[Math.max(1, capacity)];
        this.count = 0;
    }

    public boolean addEquation(double a, double b, double c) {
        if (count >= equations.length) {
            return false;
        }
        equations[count] = new LinearEquation(a, b, c);
        count++;
        return true;
    }

    public boolean checkSolution(double x, double y) {
        if (count == 0) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (!equations[i].isSatisfiedBy(x, y)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        String result = "Система рівнянь:";
        for (int i = 0; i < count; i++) {
            result += "\n  " + equations[i];
        }
        return result;
    }
}

class GovernmentBond extends AbstractAsset {
    private final double couponRatePercent;

    public GovernmentBond(String ticker, double investedAmount, double couponRatePercent) {
        super(ticker, investedAmount);
        this.couponRatePercent = couponRatePercent;
    }

    @Override
    public double calculateAnnualReturn() {
        return investedAmount * couponRatePercent / 100;
    }
}

class HarmonicSequence extends AbstractSequence {

    public HarmonicSequence() {
        super("Гармонічний ряд a(n) = 1/n");
    }

    @Override
    public double getTerm(int index) {
        return 1.0 / index;
    }
}

class HeatingUnit {
    private boolean heatingOn;
    private final double powerKw;

    public HeatingUnit(double powerKw) {
        this.powerKw = Math.max(0.0, powerKw);
        this.heatingOn = false;
    }

    public void turnOn() {
        heatingOn = true;
    }

    public void turnOff() {
        heatingOn = false;
    }

    public boolean isHeatingOn() {
        return heatingOn;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Heater[%.1f кВт, %s]", powerKw, heatingOn ? "увімкнено" : "вимкнено");
    }
}

class HeroCharacter {
    private final String nickname;
    private int baseStrength;
    private WeaponItem equippedWeapon;

    public HeroCharacter(String nickname, int baseStrength) {
        this.nickname = nickname;
        this.baseStrength = Math.max(1, baseStrength);
        this.equippedWeapon = null;
    }

    public void equip(WeaponItem newWeapon) {
        this.equippedWeapon = newWeapon;
    }

    public void unequip() {
        this.equippedWeapon = null;
    }

    public int attack() {
        int damage = baseStrength;
        if (equippedWeapon != null) {
            damage += equippedWeapon.getBonusDamage();
            equippedWeapon.useWeapon();
        }
        return damage;
    }

    @Override
    public String toString() {
        String weapon = equippedWeapon == null ? "немає" : equippedWeapon.toString();
        return "HeroCharacter{" + nickname + ", сила=" + baseStrength + ", зброя: " + weapon + "}";
    }
}

class HighSecuritySafe {
    private int pinCode;
    private double storedCash;
    private int failedAttempts;
    private boolean permanentlyBlocked;

    public HighSecuritySafe(int pinCode, double storedCash) {
        this.pinCode = pinCode;
        this.storedCash = Math.max(0.0, storedCash);
        this.failedAttempts = 0;
        this.permanentlyBlocked = false;
    }

    private boolean checkAccess(int enteredPin) {
        if (permanentlyBlocked) {
            return false;
        }
        if (enteredPin != pinCode) {
            failedAttempts++;
            if (failedAttempts >= 3) {
                permanentlyBlocked = true;
            }
            return false;
        }
        failedAttempts = 0;
        return true;
    }

    public boolean putCash(int pin, double amount) {
        if (!checkAccess(pin) || amount <= 0) {
            return false;
        }
        storedCash += amount;
        return true;
    }

    public boolean takeCash(int pin, double amount) {
        if (!checkAccess(pin) || amount <= 0 || amount > storedCash) {
            return false;
        }
        storedCash -= amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format(java.util.Locale.US, "HighSecuritySafe{cash=%.2f, failedAttempts=%d, blocked=%b}",
                storedCash, failedAttempts, permanentlyBlocked);
    }
}

class HourlyContractor extends AbstractEmployee {
    private final int hoursWorked;
    private final double hourlyRate;

    public HourlyContractor(int id, String name, double taxRate, int hoursWorked, double hourlyRate) {
        super(id, name, taxRate);
        this.hoursWorked = Math.max(0, hoursWorked);
        this.hourlyRate = Math.max(0.0, hourlyRate);
    }

    @Override
    public double calculateGrossSalary() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        int overtime = hoursWorked - 160;
        return 160 * hourlyRate + overtime * hourlyRate * 1.5;
    }
}

class ImmutableGeoPoint {
    private final double latitude;
    private final double longitude;

    public ImmutableGeoPoint(double latitude, double longitude) {
        this.latitude = Math.max(-90.0, Math.min(90.0, latitude));
        this.longitude = Math.max(-180.0, Math.min(180.0, longitude));
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public ImmutableGeoPoint shift(double dLat, double dLon) {
        return new ImmutableGeoPoint(latitude + dLat, longitude + dLon);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "GeoPoint(%.4f; %.4f)", latitude, longitude);
    }
}

class InvestmentPortfolio {
    private final String investorName;
    private final AbstractAsset[] assets;
    private int assetCount;

    public InvestmentPortfolio(String investorName, int capacity) {
        this.investorName = investorName;
        this.assets = new AbstractAsset[Math.max(1, capacity)];
        this.assetCount = 0;
    }

    public boolean addAsset(AbstractAsset asset) {
        if (asset == null || assetCount >= assets.length) {
            return false;
        }
        assets[assetCount] = asset;
        assetCount++;
        return true;
    }

    public double getTotalValue() {
        double total = 0;
        for (int i = 0; i < assetCount; i++) {
            total += assets[i].getInvestedAmount();
        }
        return total;
    }

    public double getExpectedAnnualProfit() {
        double total = 0;
        for (int i = 0; i < assetCount; i++) {
            total += assets[i].calculateAnnualReturn();
        }
        return total;
    }

    @Override
    public String toString() {
        String result = String.format(Locale.US, "Портфель %s: вартість=%.2f, очікуваний річний прибуток=%.2f",
                investorName, getTotalValue(), getExpectedAnnualProfit());
        for (int i = 0; i < assetCount; i++) {
            result += "\n  " + assets[i];
        }
        return result;
    }
}

class IonThruster extends AbstractThruster {
    private final double thrustKn;
    private final double burnRate;

    public IonThruster(String thrusterId, double thrustKn, double burnRate) {
        super(thrusterId);
        this.thrustKn = Math.max(0.0, thrustKn);
        this.burnRate = Math.max(0.0, burnRate);
    }

    @Override
    public double getThrustKn() {
        return thrustKn;
    }

    @Override
    public double getFuelBurnRate() {
        return burnRate;
    }
}

class LabMeasurement {
    private final String experimentName;
    private final double[] samples;

    public LabMeasurement(String experimentName, double[] samples) {
        this.experimentName = experimentName;
        if (samples == null) {
            this.samples = new double[0];
        } else {
            this.samples = Arrays.copyOf(samples, samples.length);
        }
    }

    public double[] getSamples() {
        return Arrays.copyOf(samples, samples.length);
    }

    public double getAverage() {
        if (samples.length == 0) {
            return 0.0;
        }
        double sum = 0;
        for (int i = 0; i < samples.length; i++) {
            sum += samples[i];
        }
        return sum / samples.length;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "LabMeasurement{experiment='%s', samples=%s, average=%.2f}",
                experimentName, Arrays.toString(samples), getAverage());
    }
}

class LandPlot {
    private final double totalPlotAreaM2;
    private final AbstractShape[] structures;
    private int count;

    public LandPlot(double totalPlotAreaM2, int capacity) {
        this.totalPlotAreaM2 = Math.max(0.0, totalPlotAreaM2);
        this.structures = new AbstractShape[Math.max(1, capacity)];
        this.count = 0;
    }

    public double getBuiltArea() {
        double built = 0;
        for (int i = 0; i < count; i++) {
            built += structures[i].getArea();
        }
        return built;
    }

    public boolean addStructure(AbstractShape s) {
        if (s == null || count >= structures.length) {
            return false;
        }
        if (getBuiltArea() + s.getArea() > totalPlotAreaM2 * 0.6) {
            return false;
        }
        structures[count] = s;
        count++;
        return true;
    }

    public double getFreeGreenArea() {
        return totalPlotAreaM2 - getBuiltArea();
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "LandPlot{ділянка=%.1f м2, забудовано=%.2f м2, газон=%.2f м2, споруд=%d}",
                totalPlotAreaM2, getBuiltArea(), getFreeGreenArea(), count);
    }
}

class LineSegment {
    private final Point2D start;
    private final Point2D end;

    public LineSegment(Point2D start, Point2D end) {
        this.start = new Point2D(start.getX(), start.getY());
        this.end = new Point2D(end.getX(), end.getY());
    }

    public Point2D getStart() {
        return new Point2D(start.getX(), start.getY());
    }

    public Point2D getEnd() {
        return new Point2D(end.getX(), end.getY());
    }

    public double getLength() {
        return start.distanceTo(end);
    }

    public Point2D getMidpoint() {
        return new Point2D((start.getX() + end.getX()) / 2, (start.getY() + end.getY()) / 2);
    }

    @Override
    public String toString() {
        return "LineSegment{" + start + " -> " + end + ", довжина=" + getLength() + "}";
    }
}

class LinearEquation {
    private final double a;
    private final double b;
    private final double c;

    public LinearEquation(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public boolean isSatisfiedBy(double x, double y) {
        return Math.abs(a * x + b * y - c) < 1e-6;
    }

    @Override
    public String toString() {
        return a + "x + " + b + "y = " + c;
    }
}

class MedicalRecord {
    private final String patientId;
    private String fullName;
    private int bloodGroup;
    private boolean rhPositive;
    private String[] allergies;

    public MedicalRecord(String patientId, String fullName, int bloodGroup, boolean rhPositive, String[] allergies) {
        this.patientId = patientId;
        this.fullName = fullName;
        if (bloodGroup >= 1 && bloodGroup <= 4) {
            this.bloodGroup = bloodGroup;
        } else {
            this.bloodGroup = 1;
        }
        this.rhPositive = rhPositive;
        if (allergies == null) {
            this.allergies = new String[0];
        } else {
            this.allergies = Arrays.copyOf(allergies, allergies.length);
        }
    }

    public String[] getAllergies() {
        return Arrays.copyOf(allergies, allergies.length);
    }

    public boolean hasAllergyTo(String substance) {
        for (int i = 0; i < allergies.length; i++) {
            if (allergies[i].equalsIgnoreCase(substance)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        String[] groups = {"", "I (O)", "II (A)", "III (B)", "IV (AB)"};
        return "MedicalRecord{id='" + patientId + "', name='" + fullName + "', кров: " + groups[bloodGroup]
                + " Rh" + (rhPositive ? "+" : "-") + ", алергії: " + Arrays.toString(allergies) + "}";
    }
}

class OrderItem {
    private final String productName;
    private final double unitPrice;
    private int quantity;

    public OrderItem(String productName, double unitPrice, int quantity) {
        this.productName = productName;
        this.unitPrice = Math.max(0.0, unitPrice);
        this.quantity = Math.max(1, quantity);
    }

    public String getProductName() {
        return productName;
    }

    public void increaseQuantity(int extra) {
        if (extra > 0) {
            quantity += extra;
        }
    }

    public double getItemTotal() {
        return unitPrice * quantity;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%-14s %2d x %8.2f = %9.2f грн", productName, quantity, unitPrice, getItemTotal());
    }
}

class ParcelOrder {
    private final String orderId;
    private double weightKg;
    private DeliveryAddress destination;
    private boolean shipped;

    public ParcelOrder(String orderId, double weightKg, DeliveryAddress destination) {
        this.orderId = orderId;
        this.weightKg = Math.max(0.0, weightKg);
        this.destination = destination;
        this.shipped = false;
    }

    public boolean changeDestination(DeliveryAddress newAddress) {
        if (shipped || newAddress == null) {
            return false;
        }
        this.destination = newAddress;
        return true;
    }

    public void markAsShipped() {
        shipped = true;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ParcelOrder{id='%s', %.1f кг, куди: %s, відправлено=%b}",
                orderId, weightKg, destination, shipped);
    }
}

class PassengerTrain {
    private final String route;
    private final TrainCarriage[] carriages;
    private int carriageCount;

    public PassengerTrain(String route, int capacity) {
        this.route = route;
        this.carriages = new TrainCarriage[Math.max(1, capacity)];
        this.carriageCount = 0;
    }

    public boolean attachCarriage(TrainCarriage c) {
        if (c == null || carriageCount >= carriages.length) {
            return false;
        }
        carriages[carriageCount] = c;
        carriageCount++;
        return true;
    }

    public int getTotalFreeSeats() {
        int total = 0;
        for (int i = 0; i < carriageCount; i++) {
            total += carriages[i].getFreeSeats();
        }
        return total;
    }

    public boolean bookTicketsInCarriage(int carriageNumber, int seatsToBook) {
        for (int i = 0; i < carriageCount; i++) {
            if (carriages[i].getCarriageNumber() == carriageNumber) {
                return carriages[i].bookSeats(seatsToBook);
            }
        }
        return false;
    }

    @Override
    public String toString() {
        String result = "Потяг " + route + ", вільних місць: " + getTotalFreeSeats();
        for (int i = 0; i < carriageCount; i++) {
            result += "\n  " + carriages[i];
        }
        return result;
    }
}

class PlasticCard {
    private final String cardNumber;
    private final String expiryDate;
    private boolean blocked;
    private final BankAccount linkedAccount;

    public PlasticCard(String cardNumber, String expiryDate, BankAccount linkedAccount) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.linkedAccount = linkedAccount;
        this.blocked = false;
    }

    public void block() {
        blocked = true;
    }

    public void unblock() {
        blocked = false;
    }

    public boolean payAtTerminal(double amount) {
        if (blocked || linkedAccount == null) {
            return false;
        }
        return linkedAccount.withdraw(amount);
    }

    @Override
    public String toString() {
        return "PlasticCard{" + cardNumber + ", до " + expiryDate + ", заблокована=" + blocked + ", " + linkedAccount + "}";
    }
}

class Playlist {
    private String name;
    private final AudioTrack[] tracks;
    private int trackCount;

    public Playlist(String name, int capacity) {
        this.name = name;
        this.tracks = new AudioTrack[Math.max(1, capacity)];
        this.trackCount = 0;
    }

    public boolean addTrack(AudioTrack track) {
        if (track == null || trackCount >= tracks.length) {
            return false;
        }
        tracks[trackCount] = track;
        trackCount++;
        return true;
    }

    public int getTotalDurationSeconds() {
        int total = 0;
        for (int i = 0; i < trackCount; i++) {
            total += tracks[i].getDurationSeconds();
        }
        return total;
    }

    @Override
    public String toString() {
        String result = "Плейлист \"" + name + "\":\n";
        for (int i = 0; i < trackCount; i++) {
            result += (i + 1) + ". " + tracks[i] + "\n";
        }
        int total = getTotalDurationSeconds();
        result += "Загальна тривалість: " + total / 60 + " хв " + total % 60 + " сек";
        return result;
    }
}

class Point2D {
    private final double x;
    private final double y;

    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double distanceTo(Point2D other) {
        double dx = other.x - x;
        double dy = other.y - y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }
}

class Polyline {
    private final Point2D[] vertices;
    private int count;

    public Polyline(int maxVertices) {
        this.vertices = new Point2D[Math.max(1, maxVertices)];
        this.count = 0;
    }

    public boolean addVertex(double x, double y) {
        if (count >= vertices.length) {
            return false;
        }
        vertices[count] = new Point2D(x, y);
        count++;
        return true;
    }

    public double getTotalLength() {
        double total = 0;
        for (int i = 0; i < count - 1; i++) {
            total += vertices[i].distanceTo(vertices[i + 1]);
        }
        return total;
    }

    public double getClosedPerimeter() {
        if (count < 2) {
            return 0.0;
        }
        return getTotalLength() + vertices[count - 1].distanceTo(vertices[0]);
    }

    @Override
    public String toString() {
        String result = "Polyline{вершин=" + count + ":";
        for (int i = 0; i < count; i++) {
            result += " " + vertices[i];
        }
        return result + "}";
    }
}

class PressureSensor extends AbstractSensor {
    private double rawReading;
    private final double calibrationFactor;

    public PressureSensor(String location, double minSafe, double maxSafe, double rawReading, double calibrationFactor) {
        super(location, minSafe, maxSafe);
        this.rawReading = rawReading;
        this.calibrationFactor = calibrationFactor;
    }

    public void setRawReading(double rawReading) {
        this.rawReading = rawReading;
    }

    @Override
    public double readValue() {
        return rawReading * calibrationFactor;
    }

    @Override
    public String getUnit() {
        return "бар";
    }
}

class ProcessorPart extends AbstractPcPart {
    private final int cores;
    private final int watts;

    public ProcessorPart(String model, double priceUah, int cores, int watts) {
        super(model, priceUah);
        this.cores = Math.max(1, cores);
        this.watts = Math.max(0, watts);
    }

    @Override
    public int getPowerConsumptionWatts() {
        return watts;
    }
}

class RadiationSensor extends AbstractSensor {
    private double microSvPerHour;

    public RadiationSensor(String location, double minSafe, double maxSafe, double microSvPerHour) {
        super(location, minSafe, maxSafe);
        this.microSvPerHour = microSvPerHour;
    }

    public void setMicroSvPerHour(double microSvPerHour) {
        this.microSvPerHour = microSvPerHour;
    }

    @Override
    public double readValue() {
        return microSvPerHour;
    }

    @Override
    public String getUnit() {
        return "мкЗв/год";
    }
}

class RaidParty {
    private final String guildName;
    private final AbstractHeroUnit[] members;
    private int memberCount;

    public RaidParty(String guildName, int capacity) {
        this.guildName = guildName;
        this.members = new AbstractHeroUnit[Math.max(1, capacity)];
        this.memberCount = 0;
    }

    public boolean addMember(AbstractHeroUnit hero) {
        if (hero == null || memberCount >= members.length) {
            return false;
        }
        members[memberCount] = hero;
        memberCount++;
        return true;
    }

    public int getTotalCombatPower() {
        int total = 0;
        for (int i = 0; i < memberCount; i++) {
            total += members[i].getCombatPower();
        }
        return total;
    }

    public boolean isReadyForRaid(int dungeonDifficulty) {
        boolean hasTank = false;
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getRole().equals("Tank")) {
                hasTank = true;
            }
        }
        return hasTank && getTotalCombatPower() > dungeonDifficulty;
    }

    @Override
    public String toString() {
        String result = "RaidParty{гільдія '" + guildName + "', сумарна сила " + getTotalCombatPower() + "}";
        for (int i = 0; i < memberCount; i++) {
            result += "\n  " + members[i];
        }
        return result;
    }
}

class RectangleShape extends AbstractShape {
    private final double width;
    private final double height;

    public RectangleShape(String color, double width, double height) {
        super(color);
        this.width = width > 0 ? width : 1.0;
        this.height = height > 0 ? height : 1.0;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }
}

class RgbColor {
    private final int red;
    private final int green;
    private final int blue;

    public RgbColor(int red, int green, int blue) {
        this.red = clamp(red);
        this.green = clamp(green);
        this.blue = clamp(blue);
    }

    private static int clamp(int val) {
        return Math.max(0, Math.min(255, val));
    }

    public String toHex() {
        return String.format("#%02X%02X%02X", red, green, blue);
    }

    public RgbColor invert() {
        return new RgbColor(255 - red, 255 - green, 255 - blue);
    }

    public RgbColor mixWith(RgbColor other) {
        return new RgbColor((red + other.red) / 2, (green + other.green) / 2, (blue + other.blue) / 2);
    }

    @Override
    public String toString() {
        return "RgbColor(" + red + ", " + green + ", " + blue + ") " + toHex();
    }
}

class SalariedEmployee extends AbstractEmployee {
    private final double monthlySalary;
    private final double bonus;

    public SalariedEmployee(int id, String name, double taxRate, double monthlySalary, double bonus) {
        super(id, name, taxRate);
        this.monthlySalary = Math.max(0.0, monthlySalary);
        this.bonus = Math.max(0.0, bonus);
    }

    @Override
    public double calculateGrossSalary() {
        return monthlySalary + bonus;
    }
}

class ServerNode {
    private final String ipAddress;
    private final int totalRamGb;
    private int usedRamGb;
    private boolean online;

    public ServerNode(String ipAddress, int totalRamGb, int usedRamGb, boolean online) {
        this.ipAddress = ipAddress;
        this.totalRamGb = Math.max(1, totalRamGb);
        this.usedRamGb = Math.max(0, Math.min(this.totalRamGb, usedRamGb));
        this.online = online;
    }

    public int getFreeRamGb() {
        return totalRamGb - usedRamGb;
    }

    public boolean isOnline() {
        return online;
    }

    public boolean reserveRam(int gb) {
        if (!online || gb <= 0 || gb > getFreeRamGb()) {
            return false;
        }
        usedRamGb += gb;
        return true;
    }

    @Override
    public String toString() {
        return ipAddress + " (" + (online ? "online" : "offline") + ", RAM " + usedRamGb + "/" + totalRamGb + " ГБ)";
    }
}

class ShoppingOrder {
    private final OrderItem[] items;
    private int itemCount;

    public ShoppingOrder(int maxItems) {
        this.items = new OrderItem[Math.max(1, maxItems)];
        this.itemCount = 0;
    }

    public void addItem(String name, double price, int qty) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getProductName().equals(name)) {
                items[i].increaseQuantity(qty);
                return;
            }
        }
        if (itemCount < items.length) {
            items[itemCount] = new OrderItem(name, price, qty);
            itemCount++;
        } else {
            System.out.println("Кошик заповнений, товар \"" + name + "\" не додано");
        }
    }

    public double calculateGrandTotal() {
        double total = 0;
        for (int i = 0; i < itemCount; i++) {
            total += items[i].getItemTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        String result = "-------------- ЧЕК --------------\n";
        for (int i = 0; i < itemCount; i++) {
            result += items[i] + "\n";
        }
        result += String.format(Locale.US, "РАЗОМ:%30.2f грн%n", calculateGrandTotal());
        result += "---------------------------------";
        return result;
    }
}

class SignalProcessor {
    private final AbstractFilter[] pipeline;
    private int filterCount;

    public SignalProcessor(int capacity) {
        this.pipeline = new AbstractFilter[Math.max(1, capacity)];
        this.filterCount = 0;
    }

    public boolean addFilter(AbstractFilter filter) {
        if (filter == null || filterCount >= pipeline.length) {
            return false;
        }
        pipeline[filterCount] = filter;
        filterCount++;
        return true;
    }

    public double[] process(double[] signal) {
        if (signal == null) {
            return new double[0];
        }
        double[] result = Arrays.copyOf(signal, signal.length);
        for (int f = 0; f < filterCount; f++) {
            for (int i = 0; i < result.length; i++) {
                result[i] = pipeline[f].processSample(result[i]);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        String result = "SignalProcessor{конвеєр:";
        for (int i = 0; i < filterCount; i++) {
            result += " -> " + pipeline[i];
        }
        return result + "}";
    }
}

class SmartDevice {
    private final String name;
    private final Battery battery;
    private final Display display;
    private boolean poweredOn;

    public SmartDevice(String name, int capacityMah, double diagonalInches, int brightnessPercent) {
        this.name = name;
        this.battery = new Battery(capacityMah, 100);
        this.display = new Display(diagonalInches, brightnessPercent);
        this.poweredOn = true;
    }

    public void setBrightness(int percent) {
        display.setBrightnessPercent(percent);
    }

    public void watchVideo(int minutes) {
        if (!poweredOn) {
            System.out.println(name + " вимкнений, відео не запуститься");
            return;
        }
        int blocks = minutes / 10;
        int lossPerBlock = display.getBrightnessPercent() > 70 ? 2 : 1;
        battery.drain(blocks * lossPerBlock);
        if (battery.getChargePercent() == 0) {
            poweredOn = false;
            System.out.println(name + " розрядився і вимкнувся");
        }
    }

    @Override
    public String toString() {
        return "SmartDevice{" + name + ", " + battery + ", " + display + ", увімкнений=" + poweredOn + "}";
    }
}

class SmartLab {
    private final EmergencySiren siren;
    private final AbstractSensor[] sensors;
    private int sensorCount;

    public SmartLab(int sensorsCapacity) {
        this.siren = new EmergencySiren();
        this.sensors = new AbstractSensor[Math.max(1, sensorsCapacity)];
        this.sensorCount = 0;
    }

    public boolean addSensor(AbstractSensor sensor) {
        if (sensor == null || sensorCount >= sensors.length) {
            return false;
        }
        sensors[sensorCount] = sensor;
        sensorCount++;
        return true;
    }

    public void runDiagnostics() {
        boolean alarm = false;
        for (int i = 0; i < sensorCount; i++) {
            if (sensors[i].isAlarmTriggered()) {
                alarm = true;
                System.out.println("ТРИВОГА: " + sensors[i]);
            } else {
                System.out.println("Норма: " + sensors[i]);
            }
        }
        if (alarm) {
            siren.activate();
            System.out.println("Сирену увімкнено!");
        } else {
            System.out.println("Усі датчики в нормі.");
        }
    }

    @Override
    public String toString() {
        return "SmartLab{датчиків: " + sensorCount + ", " + siren + "}";
    }
}

class SolarPowerPlant extends AbstractPowerPlant {
    private double sunIntensityFactor;

    public SolarPowerPlant(String stationName, double baseCapacityMw, double sunIntensityFactor) {
        super(stationName, baseCapacityMw);
        this.sunIntensityFactor = Math.max(0.0, Math.min(1.0, sunIntensityFactor));
    }

    @Override
    public double generateMegawatts() {
        return baseCapacityMw * sunIntensityFactor;
    }
}

abstract class Solid3D {
    private final String materialName;
    private final double densityKgPerM3;

    public Solid3D(String materialName, double densityKgPerM3) {
        this.materialName = materialName;
        this.densityKgPerM3 = Math.max(0.0, densityKgPerM3);
    }

    public abstract double getVolume();

    public abstract double getSurfaceArea();

    public final double getMassKg() {
        return densityKgPerM3 * getVolume();
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s{%s, V=%.5f м3, S=%.4f м2, маса=%.2f кг}",
                getClass().getSimpleName(), materialName, getVolume(), getSurfaceArea(), getMassKg());
    }
}

class Spacecraft {
    private final String shipName;
    private final double dryMassTons;
    private final AbstractThruster[] thrusters;
    private int count;

    public Spacecraft(String shipName, double dryMassTons, int thrustersCapacity) {
        this.shipName = shipName;
        this.dryMassTons = dryMassTons > 0 ? dryMassTons : 1.0;
        this.thrusters = new AbstractThruster[Math.max(1, thrustersCapacity)];
        this.count = 0;
    }

    public boolean installThruster(AbstractThruster thruster) {
        if (thruster == null || count >= thrusters.length) {
            return false;
        }
        thrusters[count] = thruster;
        count++;
        return true;
    }

    public double getTotalThrustKn() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += thrusters[i].getThrustKn();
        }
        return total;
    }

    public double getInitialAcceleration() {
        return getTotalThrustKn() / dryMassTons;
    }

    @Override
    public String toString() {
        String result = String.format(Locale.US, "Spacecraft{'%s', маса=%.1f т, тяга=%.2f кН, прискорення=%.3f м/с2}",
                shipName, dryMassTons, getTotalThrustKn(), getInitialAcceleration());
        for (int i = 0; i < count; i++) {
            result += "\n  " + thrusters[i];
        }
        return result;
    }
}

class Sphere3D extends Solid3D {
    private final double radius;

    public Sphere3D(String materialName, double densityKgPerM3, double radius) {
        super(materialName, densityKgPerM3);
        this.radius = radius > 0 ? radius : 1.0;
    }

    @Override
    public double getVolume() {
        return 4.0 / 3.0 * Math.PI * radius * radius * radius;
    }

    @Override
    public double getSurfaceArea() {
        return 4 * Math.PI * radius * radius;
    }
}

class SquareNumbersSequence extends AbstractSequence {

    public SquareNumbersSequence() {
        super("Квадрати чисел a(n) = n^2");
    }

    @Override
    public double getTerm(int index) {
        return (double) index * index;
    }
}

class TankWarrior extends AbstractHeroUnit {
    private final int armor;

    public TankWarrior(String name, int hp, int armor) {
        super(name, hp);
        this.armor = Math.max(0, armor);
    }

    @Override
    public int getCombatPower() {
        return hp / 2 + armor * 5;
    }

    @Override
    public String getRole() {
        return "Tank";
    }
}

class TemperatureSensor {
    private double currentTemp;

    public TemperatureSensor(double currentTemp) {
        this.currentTemp = currentTemp;
    }

    public double getCurrentTemp() {
        return currentTemp;
    }

    public void measure(double newTemp) {
        this.currentTemp = newTemp;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Sensor[%.1f °C]", currentTemp);
    }
}

class TrainCarriage {
    private final int carriageNumber;
    private final String type;
    private final int totalSeats;
    private int occupiedSeats;

    public TrainCarriage(int carriageNumber, String type, int totalSeats) {
        this.carriageNumber = carriageNumber;
        this.type = type;
        this.totalSeats = Math.max(1, totalSeats);
        this.occupiedSeats = 0;
    }

    public int getCarriageNumber() {
        return carriageNumber;
    }

    public int getFreeSeats() {
        return totalSeats - occupiedSeats;
    }

    public boolean bookSeats(int seats) {
        if (seats <= 0 || seats > getFreeSeats()) {
            return false;
        }
        occupiedSeats += seats;
        return true;
    }

    @Override
    public String toString() {
        return "Вагон " + carriageNumber + " (" + type + "): " + occupiedSeats + "/" + totalSeats + " місць зайнято";
    }
}

class UltraLzmaCompressor extends AbstractCompressor {
    private static final int HEADER_BYTES = 128;

    public UltraLzmaCompressor() {
        super("Ultra LZMA");
    }

    @Override
    public int estimateCompressedSize(int originalSizeBytes) {
        return (int) Math.round(originalSizeBytes * 0.30) + HEADER_BYTES;
    }
}

class UniversityCourse {
    private final String courseTitle;
    private final CourseModule[] modules;
    private int moduleCount;

    public UniversityCourse(String courseTitle, int capacity) {
        this.courseTitle = courseTitle;
        this.modules = new CourseModule[Math.max(1, capacity)];
        this.moduleCount = 0;
    }

    public boolean addModule(CourseModule module) {
        if (module == null || moduleCount >= modules.length) {
            return false;
        }
        modules[moduleCount] = module;
        moduleCount++;
        return true;
    }

    public double getEctsCredits() {
        int totalHours = 0;
        for (int i = 0; i < moduleCount; i++) {
            totalHours += modules[i].getTotalHours();
        }
        return totalHours / 30.0;
    }

    public boolean isScoreBalanced() {
        double sum = 0;
        for (int i = 0; i < moduleCount; i++) {
            sum += modules[i].getMaxScore();
        }
        return Math.abs(sum - 100.0) < 1e-9;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "UniversityCourse{'%s', модулів: %d, кредитів ЄКТС: %.2f, сума балів = 100: %b}",
                courseTitle, moduleCount, getEctsCredits(), isScoreBalanced());
    }
}

class VideoCardPart extends AbstractPcPart {
    private final int vramGb;
    private final int watts;

    public VideoCardPart(String model, double priceUah, int vramGb, int watts) {
        super(model, priceUah);
        this.vramGb = Math.max(1, vramGb);
        this.watts = Math.max(0, watts);
    }

    @Override
    public int getPowerConsumptionWatts() {
        return watts;
    }
}

class WeaponItem {
    private final String name;
    private final int bonusDamage;
    private int durability;

    public WeaponItem(String name, int bonusDamage, int durability) {
        this.name = name;
        this.bonusDamage = Math.max(0, bonusDamage);
        this.durability = Math.max(0, Math.min(100, durability));
    }

    public int getBonusDamage() {
        if (durability == 0) {
            return 0;
        }
        return bonusDamage;
    }

    public void useWeapon() {
        durability = Math.max(0, durability - 10);
    }

    @Override
    public String toString() {
        return "WeaponItem{" + name + ", бонус=" + getBonusDamage() + ", міцність=" + durability + "}";
    }
}

class WindPowerPlant extends AbstractPowerPlant {
    private double windSpeedMs;

    public WindPowerPlant(String stationName, double baseCapacityMw, double windSpeedMs) {
        super(stationName, baseCapacityMw);
        this.windSpeedMs = windSpeedMs;
    }

    @Override
    public double generateMegawatts() {
        if (windSpeedMs < 3 || windSpeedMs > 25) {
            return 0.0;
        }
        if (windSpeedMs >= 12) {
            return baseCapacityMw;
        }
        double ratio = windSpeedMs / 12.0;
        return baseCapacityMw * ratio * ratio * ratio;
    }
}

class ZipCompressor extends AbstractCompressor {

    public ZipCompressor() {
        super("ZIP");
    }

    @Override
    public int estimateCompressedSize(int originalSizeBytes) {
        return (int) Math.round(originalSizeBytes * 0.55);
    }
}
