import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.*;

public class VendorIntegrationHub {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String uri = "mongodb://localhost:27017";
        MongoClient mongoClient = MongoClients.create(uri);
        MongoDatabase database = mongoClient.getDatabase("integrationHub");
        MongoCollection<Document> vendors = database.getCollection("vendors");

        System.out.println("---- Vendor Integration Hub ----");

        while (true) {
            System.out.println("\n1. Register Vendor");
            System.out.println("2. Update Vendor Status");
            System.out.println("3. View All Vendors");
            System.out.println("4. Run Integration Health Check");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter vendor name: ");
                String name = sc.nextLine();
                System.out.print("Enter service type (e.g., Payments, Shipping, CRM): ");
                String serviceType = sc.nextLine();
                System.out.print("Enter API endpoint: ");
                String api = sc.nextLine();
                System.out.print("Enter initial status (Active/Pending/Disconnected): ");
                String status = sc.nextLine();

                Document doc = new Document("vendorName", name)
                        .append("serviceType", serviceType)
                        .append("apiEndpoint", api)
                        .append("status", status)
                        .append("lastUpdated", new Date());

                vendors.insertOne(doc);
                System.out.println("✅ Vendor registered successfully!");
            }

            else if (choice == 2) {
                System.out.print("Enter vendor name: ");
                String name = sc.nextLine();
                Document vendor = vendors.find(new Document("vendorName", name)).first();

                if (vendor == null) {
                    System.out.println("❌ Vendor not found!");
                } else {
                    System.out.print("Enter new status (Active/Pending/Disconnected): ");
                    String newStatus = sc.nextLine();

                    vendors.updateOne(
                            new Document("vendorName", name),
                            new Document("$set", new Document("status", newStatus)
                                    .append("lastUpdated", new Date()))
                    );
                    System.out.println("✅ Vendor status updated!");
                }
            }

            else if (choice == 3) {
                System.out.println("\n--- Registered Vendors ---");
                for (Document doc : vendors.find()) {
                    System.out.println("Vendor: " + doc.getString("vendorName"));
                    System.out.println("Service: " + doc.getString("serviceType"));
                    System.out.println("API: " + doc.getString("apiEndpoint"));
                    System.out.println("Status: " + doc.getString("status"));
                    System.out.println("Last Updated: " + doc.getDate("lastUpdated"));
                    System.out.println("------------------------------");
                }
            }

            else if (choice == 4) {
                System.out.println("\nRunning integration checks...");
                for (Document doc : vendors.find()) {
                    String vendorName = doc.getString("vendorName");
                    String status = doc.getString("status");
                    // Simulated health check
                    String newStatus = simulateIntegrationCheck(status);
                    if (!status.equals(newStatus)) {
                        vendors.updateOne(
                                new Document("vendorName", vendorName),
                                new Document("$set", new Document("status", newStatus)
                                        .append("lastUpdated", new Date()))
                        );
                        System.out.println("⚙️ Vendor " + vendorName + " status changed to: " + newStatus);
                    } else {
                        System.out.println("✅ Vendor " + vendorName + " remains " + status);
                    }
                }
                System.out.println("All integrations checked.\n");
            }

            else if (choice == 5) {
                System.out.println("Exiting Vendor Integration Hub...");
                mongoClient.close();
                break;
            }

            else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // Simulates a health check logic for integrations
    private static String simulateIntegrationCheck(String currentStatus) {
        Random rand = new Random();
        int result = rand.nextInt(100);
        if (result < 70) return "Active"; // 70% uptime
        else if (result < 90) return "Pending"; // 20% reconnecting
        else return "Disconnected"; // 10% failure
    }
}
