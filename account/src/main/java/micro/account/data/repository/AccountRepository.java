package micro.account.data.repository;

import micro.account.data.dto.CustomerDTO;
import micro.account.data.dto.ReportDTO;
import micro.account.data.dto.SummaryDTO;
import micro.account.data.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    List<Account> findByCif(String cif);
    boolean existsByAccountNumber(String accountNumber);
    Optional<Account> findByAccountNumber(String accountNumber);


    @Query(value = """
            SELECT c.cif AS cif,
                   COUNT(a.id) AS accountCount,
                   SUM(a.balance) AS totalBalance
            FROM customer c
            JOIN account a ON a.cif = c.cif
            GROUP BY c.name, c.address
            HAVING SUM(a.balance) > 0
            ORDER BY SUM(a.balance) DESC
            """, nativeQuery = true)
    List<SummaryDTO> totalBalancePerCustomer();

    @Query(value = """
            SELECT c.cif AS cif, c.name AS name
            FROM customer c
            LEFT JOIN account a ON a.cif = c.cif
            WHERE a.id IS NULL
            """, nativeQuery = true)
    List<CustomerDTO> customersWithoutAccount();

    @Query(value = """
        SELECT TO_CHAR(created_at, 'YYYY-MM') AS createdMonth,
               COUNT(*) AS accountCount,
               SUM(balance) AS totalBalance
        FROM account
        GROUP BY TO_CHAR(created_at, 'YYYY-MM')
        ORDER BY createdMonth
        """, nativeQuery = true)
    List<ReportDTO> createdPerMonth();
}
