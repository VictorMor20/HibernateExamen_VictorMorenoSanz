import modelo.Pedido;
import modelo.PedidoLinea;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //SELECT

        /*try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<PedidoLinea> id_igual = session
                    .createQuery("FROM PedidoLinea WHERE id >= :idIgual", PedidoLinea.class)
                    .setParameter("idIgual", 2L)
                    .list();
            System.out.println("Pedidos con el id: " + id_igual.size());
        } catch (Exception e) {
            e.printStackTrace();
        }*/


        //INSERT
/*
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            // 🔥 Cargar pedido existente (cambia el ID por uno real)
            Pedido pedido = session.get(Pedido.class, 1L);

            PedidoLinea linea = new PedidoLinea(
                    "hola@gmail.com",
                    3,
                    BigDecimal.valueOf(5623.0)
            );

            linea.setPedido(pedido);  // 💡 ESTO ES LO QUE FALTABA

            session.persist(linea);

            tx.commit();

            System.out.println("PedidoLinea guardada correctamente");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }


        HibernateUtil.shutdown();*/

        //DELETE
        /*Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession();) {
            tx=session.beginTransaction();
            PedidoLinea alumno=session.get(PedidoLinea.class,5L);

            if(alumno!=null){
                session.remove(alumno);
                tx.commit();
                System.out.println("Pedido eliminado");
            }
        } catch (Exception e) {
            if(tx !=null){
                tx.rollback();
                e.printStackTrace();
            }
        }*/

        //UPDATE

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            // 1️⃣ Recuperar PedidoLinea existente
            PedidoLinea linea = session.get(PedidoLinea.class, 1L);

            if (linea != null) {

                // 2️⃣ Modificar propiedades
                linea.setProducto("nuevo_producto@gmail.com");
                linea.setCantidad(10);
                linea.setPrecioUnitario(BigDecimal.valueOf(999.99));

                // 🔥 NO necesitas llamar a update()
                // Hibernate detecta los cambios automáticamente (dirty checking)

                tx.commit();

                System.out.println("PedidoLinea actualizada: " + linea);

            } else {
                System.out.println("PedidoLinea no encontrada");
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }




    }
}