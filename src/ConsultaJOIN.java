import modelo.PedidoLinea;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ConsultaJOIN {
    public static void main(String[] args) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            // 🔥 HQL con JOIN FETCH para traer Pedido junto con cada línea
            List<PedidoLinea> lineas = session
                    .createQuery(
                            "FROM PedidoLinea l JOIN FETCH l.pedido WHERE l.pedido.id = :pedidoId ORDER BY l.producto",
                            PedidoLinea.class
                    )
                    .setParameter("pedidoId", 1L) // ← cambia el ID que quieras buscar
                    .list();

            tx.commit();

            System.out.println("Líneas encontradas: " + lineas.size());

            for (PedidoLinea l : lineas) {
                // Aquí l.getPedido() ya está cargado
                System.out.println("Línea: " + l + " | Pedido: " + l.getPedido());
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
