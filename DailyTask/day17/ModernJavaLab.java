
import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.Locale;

sealed interface Shape permits Circle, Rectangle, Triangle {
}

record Circle(double radius) implements Shape {

    Circle {
        if (!Double.isFinite(radius) || radius <= 0) {
            throw new IllegalArgumentException(
                "Radius must be positive and finite"
            );
        }
    }
}

record Rectangle(double length, double width) implements Shape {

    Rectangle {
        if (!Double.isFinite(length)
                || !Double.isFinite(width)
                || length <= 0 || width <= 0) {

            throw new IllegalArgumentException(
                "Invalid rectangle dimensions"
            );
        }
    }
}

record Triangle(double base, double height) implements Shape {

    Triangle {
        if (!Double.isFinite(base)
                || !Double.isFinite(height)
                || base <= 0 || height <= 0) {

            throw new IllegalArgumentException(
                "Invalid triangle dimensions"
            );
        }
    }
}


record Invoice(
        String customer,
        String product,
        int quantity,
        double unitPrice) {

    Invoice {

        if (customer == null || customer.isBlank()) {
            throw new IllegalArgumentException(
                "Customer name is required"
            );
        }

        if (product == null || product.isBlank()) {
            throw new IllegalArgumentException(
                "Product name is required"
            );
        }

        if (quantity <= 0
                || !Double.isFinite(unitPrice)
                || unitPrice <= 0) {

            throw new IllegalArgumentException(
                "Invalid quantity or price"
            );
        }

        customer = customer.strip();
        product = product.strip();
    }

    public double total() {
        return quantity * unitPrice;
    }
}

public class ModernJavaLab {

    
    public static double calculateArea(Shape shape) {

        return switch (shape) {

            case Circle c ->
                Math.PI * c.radius() * c.radius();

            case Rectangle r ->
                r.length() * r.width();

            case Triangle t ->
                0.5 * t.base() * t.height();
        };
    }

    
    public static void describeShape(Shape shape) {

        if (shape instanceof Circle c) {

            System.out.println(
                "Circle Radius: " + c.radius()
            );

        } else if (shape instanceof Rectangle r) {

            System.out.println(
                "Rectangle Length: " + r.length()
                + ", Width: " + r.width()
            );

        } else if (shape instanceof Triangle t) {

            System.out.println(
                "Triangle Base: " + t.base()
                + ", Height: " + t.height()
            );
        }
    }

    
    public static String generateInvoiceEmail(Invoice invoice) {

        return String.format(Locale.US, """
                Dear %s,

                Thank you for your purchase.

                INVOICE DETAILS
                Product: %s
                Quantity: %d
                Unit Price: Rs. %.2f
                Total Amount: Rs. %.2f

                Regards,
                Sales Team
                """,
                invoice.customer(),
                invoice.product(),
                invoice.quantity(),
                invoice.unitPrice(),
                invoice.total()
        );
    }

   
    public static void demonstrateCollections() {

        System.out.println("\n3. IMMUTABLE COLLECTIONS");

        var languages = List.of("Java", "Python", "SQL");

        var roles = Set.of("Admin", "Student", "Faculty");

        var prices = Map.of(
            "Laptop", 50000,
            "Mouse", 500,
            "Keyboard", 1000
        );

        System.out.println("Languages: " + languages);
        System.out.println("Roles: " + roles);
        System.out.println("Prices: " + prices);

        try {

            languages.add("HTML");

        } catch (UnsupportedOperationException e) {

            System.out.println(
                "Error: List.of() cannot be modified."
            );

            System.out.println(
                "Exception: " + e.getClass().getSimpleName()
            );
        }

        System.out.println(
            "Application continues successfully."
        );
    }

   
    public static void demonstrateStrings() {

        System.out.println("\n4. MODERN STRING METHODS");

        var input = "   Java Programming   ";

        System.out.println("Original: [" + input + "]");

        System.out.println(
            "After strip(): [" + input.strip() + "]"
        );

        var emptyInput = "   ";

        System.out.println(
            "Is blank: " + emptyInput.isBlank()
        );

        System.out.println(
            "Repeat: " + "Java ".repeat(3)
        );

        var multiline = """
                Java
                Python
                SQL
                """;

        System.out.println(
            "Number of lines: " + multiline.lines().count()
        );

        System.out.println("Languages:");

        multiline.lines()
                .forEach(System.out::println);
    }

    public static void main(String[] args) {

        System.out.println(
            "===== MODERN JAVA LAB ====="
        );

        
        System.out.println("\n1. SHAPE AREA CALCULATOR");

        var shapes = List.<Shape>of(
            new Circle(5),
            new Rectangle(6, 4),
            new Triangle(8, 5)
        );

        for (var shape : shapes) {

            describeShape(shape);

            System.out.printf(
                Locale.US,
                "Area: %.2f%n%n",
                calculateArea(shape)
            );
        }

        
        try {

            new Circle(-5);

        } catch (IllegalArgumentException e) {

            System.out.println(
                "Validation Error: " + e.getMessage()
            );
        }

      
        System.out.println("\n2. INVOICE EMAIL");

        var invoice = new Invoice(
            "   Priya   ",
            "Keyboard",
            2,
            750.0
        );

        System.out.println(
            generateInvoiceEmail(invoice)
        );

        demonstrateCollections();

        demonstrateStrings();

        System.out.println(
            "\nModern Java Lab completed successfully."
        );
    }
}
