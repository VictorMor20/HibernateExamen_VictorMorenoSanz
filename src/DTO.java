import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class DTO {
    public static void main(String[] args) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            List<LineaDTO> lineas = session
                    .createQuery("""
                    SELECT new LineaDTO(
                        l.producto,
                        l.cantidad,
                        l.precioUnitario
                    )
                    FROM PedidoLinea l
                    WHERE l.pedido.id = :pedidoId
                    ORDER BY l.producto
                    """, LineaDTO.class)
                    .setParameter("pedidoId", 1L) // cambia por el ID real
                    .getResultList();

            tx.commit();

            lineas.forEach(System.out::println);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
