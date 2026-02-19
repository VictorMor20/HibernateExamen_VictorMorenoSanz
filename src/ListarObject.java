import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;
import java.util.List;

public class ListarObject {
    public static void main(String[] args) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            List<Object[]> resultados = session
                    .createQuery("""
                    SELECT l.pedido.id, SUM(l.cantidad * l.precioUnitario)
                    FROM PedidoLinea l
                    WHERE l.pedido.estado <> :estadoExcluido
                    GROUP BY l.pedido.id
                    ORDER BY l.pedido.id
                    """, Object[].class)
                    .setParameter("estadoExcluido", "CANCELADO") // cambia por el estado real
                    .getResultList();

            tx.commit();

            for (Object[] fila : resultados) {
                Long pedidoId = (Long) fila[0];
                BigDecimal total = (BigDecimal) fila[1];

                System.out.println("Pedido ID: " + pedidoId + " | Total: " + total);
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
