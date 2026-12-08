import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Repositorio alternativo que mantiene el orden de insercion y registra
 * el historial de operaciones de almacenamiento para auditoria.
 */
public class InMemoryAuditOrderRepository implements OrderRepository {
    private final Map<String, Order> storage = new LinkedHashMap<>();
    private final List<String> auditLog = new ArrayList<>();

    @Override
    public void save(Order order) {
        storage.put(order.getId(), order);
        auditLog.add("SAVED:" + order.getId());
    }

    @Override
    public Order find(String id) {
        return storage.get(id);
    }

    public List<String> getAuditLog() {
        return Collections.unmodifiableList(auditLog);
    }
}
