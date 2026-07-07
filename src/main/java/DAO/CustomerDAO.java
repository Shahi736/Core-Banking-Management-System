
package DAO;
import Entity.Customer;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
public class CustomerDAO {
    // METHOD 1: SAVE
    public void save(Customer customer) {
        Session session = HibernateUtil.openSession();
        Transaction tx  = null;
        try {
            tx = session.beginTransaction();
            session.persist(customer);
            tx.commit();
            System.out.println("Customer saved: "
                    + customer.getName());

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Save failed: "
                    + e.getMessage());
            throw e;
        } finally {
            session.close();
        }
    }

    public Customer findById(Long id) {
        Session session = HibernateUtil.openSession();
        try {
            Customer customer = session.get(Customer.class, id);
            if (customer == null) {
                System.out.println("Customer not found: id=" + id);
            }
            return customer;

        } catch (Exception e) {
            System.out.println("FindById failed: "
                    + e.getMessage());
            throw e;
        } finally {
            session.close();
        }
    }

    public Customer findByEmail(String email) {
        Session session = HibernateUtil.openSession();
        try {
            return session.createQuery(
                            "FROM Customer WHERE email = :email",
                            Customer.class)
                    .setParameter("email", email)
                    .uniqueResult();

        } catch (Exception e) {
            System.out.println("FindByEmail failed: "
                    + e.getMessage());
            throw e;
        } finally {
            session.close();
        }
    }

    public Customer findByPhone(String phone) {
        Session session = HibernateUtil.openSession();
        try {
            return session.createQuery(
                            "FROM Customer WHERE phone = :phone",
                            Customer.class)
                    .setParameter("phone", phone)
                    .uniqueResult();

        } catch (Exception e) {
            System.out.println("FindByPhone failed: "
                    + e.getMessage());
            throw e;
        } finally {
            session.close();
        }
    }

    // ════════════════════════════════════════════════════
    // METHOD 5: FIND ALL — with pagination
    // ════════════════════════════════════════════════════
    public List<Customer> findAll(int page, int size) {
        Session session = HibernateUtil.openSession();
        try {
            return session.createQuery(
                            "FROM Customer ORDER BY id ASC",
                            Customer.class)
                    .setFirstResult(page * size)
                    .setMaxResults(size)
                    .list();

        } catch (Exception e) {
            System.out.println("FindAll failed: "
                    + e.getMessage());
            throw e;
        } finally {
            session.close();
        }
    }

    public List<Customer> searchByName(String name) {
        Session session = HibernateUtil.openSession();
        try {
            return session.createQuery(
                            "FROM Customer WHERE name LIKE :name"
                                    + " ORDER BY name ASC",
                            Customer.class)
                    .setParameter("name", "%" + name + "%")
                    .list();

        } catch (Exception e) {
            System.out.println("SearchByName failed: "
                    + e.getMessage());
            throw e;
        } finally {
            session.close();
        }
    }

    public void update(Customer customer) {
        Session session = HibernateUtil.openSession();
        Transaction tx  = null;
        try {
            tx = session.beginTransaction();
            session.update(customer);
            tx.commit();
            System.out.println("Customer updated: "
                    + customer.getName());

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Update failed: "
                    + e.getMessage());
            throw e;
        } finally {
            session.close();
        }
    }

    // ════════════════════════════════════════════════════
    // METHOD 8: UPDATE EMAIL
    // ════════════════════════════════════════════════════
    public void updateEmail(Long id, String newEmail) {
        Session session = HibernateUtil.openSession();
        Transaction tx  = null;
        try {
            tx = session.beginTransaction();

            Customer existing = findByEmail(newEmail);
            if (existing != null
                    && !existing.getId().equals(id)) {
                System.out.println("Email already in use!");
                tx.rollback();
                return;
            }

            Customer customer = session.get(Customer.class, id);
            if (customer != null) {
                customer.setEmail(newEmail);
                session.update(customer);
                tx.commit();
                System.out.println("Email updated!");
            } else {
                System.out.println("Customer not found!");
                tx.rollback();
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("UpdateEmail failed: "
                    + e.getMessage());
            throw e;
        } finally {
            session.close();
        }
    }

    public void updatePhone(Long id, String newPhone) {
        Session session = HibernateUtil.openSession();
        Transaction tx  = null;
        try {
            tx = session.beginTransaction();
            Customer customer = session.get(Customer.class, id);

            if (customer != null) {
                customer.setPhone(newPhone);
                session.update(customer);
                tx.commit();
                System.out.println("Phone updated!");
            } else {
                System.out.println("Customer not found!");
                tx.rollback();
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("UpdatePhone failed: "
                    + e.getMessage());
            throw e;
        } finally {
            session.close();
        }
    }

    // ════════════════════════════════════════════════════
    // METHOD 10: DELETE
    // ════════════════════════════════════════════════════
    public void delete(Long id) {
        Session session = HibernateUtil.openSession();
        Transaction tx  = null;
        try {
            tx = session.beginTransaction();
            Customer customer = session.get(Customer.class, id);

            if (customer != null) {
                session.delete(customer);
                tx.commit();
                System.out.println("Customer deleted: id=" + id);
            } else {
                System.out.println("Customer not found: id=" + id);
                tx.rollback();
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Delete failed: "
                    + e.getMessage());
            throw e;
        } finally {
            session.close();
        }
    }
    public Long count() {
        Session session = HibernateUtil.openSession();
        try {
            return session.createQuery(
                            "SELECT COUNT(c) FROM Customer c",
                            Long.class)
                    .uniqueResult();

        } catch (Exception e) {
            System.out.println("Count failed: "
                    + e.getMessage());
            throw e;
        } finally {
            session.close();
        }
    }
    public boolean existsById(Long id) {
        Session session = HibernateUtil.openSession();
        try {
            Customer customer = session.get(Customer.class, id);
            return customer != null;

        } catch (Exception e) {
            return false;
        } finally {
            session.close();
        }
    }

    public boolean existsByEmail(String email) {
        return findByEmail(email) != null;
    }
}