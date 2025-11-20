// Step 1: Shape interface
interface Shape {
    void draw();
}

// Step 2: Concrete classes implementing Shape
class Rectangle implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

class Square implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Square");
    }
}

class RoundedRectangle implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Rounded Rectangle");
    }
}

class RoundedSquare implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Rounded Square");
    }
}

// Step 3: Abstract Factory
abstract class AbstractFactory {
    abstract Shape getShape(String shapeType);
}

// Step 4: Concrete Factories
class ShapeFactory extends AbstractFactory {
    @Override
    Shape getShape(String shapeType) {
        if (shapeType.equalsIgnoreCase("RECTANGLE")) {
            return new Rectangle();
        } else if (shapeType.equalsIgnoreCase("SQUARE")) {
            return new Square();
        }
        return null;
    }
}

class RoundedShapeFactory extends AbstractFactory {
    @Override
    Shape getShape(String shapeType) {
        if (shapeType.equalsIgnoreCase("RECTANGLE")) {
            return new RoundedRectangle();
        } else if (shapeType.equalsIgnoreCase("SQUARE")) {
            return new RoundedSquare();
        }
        return null;
    }
}

// Step 5: Factory Producer
class FactoryProducer {
    public static AbstractFactory getFactory(boolean rounded) {
        if (rounded) {
            return new RoundedShapeFactory();
        } else {
            return new ShapeFactory();
        }
    }
}

// Step 6: Client Code
public class s17q1 {
    public static void main(String[] args) {
        // Get normal shape factory
        AbstractFactory shapeFactory = FactoryProducer.getFactory(false);

        Shape shape1 = shapeFactory.getShape("RECTANGLE");
        shape1.draw();

        Shape shape2 = shapeFactory.getShape("SQUARE");
        shape2.draw();

        // Get rounded shape factory
        AbstractFactory roundedFactory = FactoryProducer.getFactory(true);

        Shape shape3 = roundedFactory.getShape("RECTANGLE");
        shape3.draw();

        Shape shape4 = roundedFactory.getShape("SQUARE");
        shape4.draw();
    }
}

