package com.dwkuznetsov.finance.repository;

import com.dwkuznetsov.finance.model.Category;
import com.dwkuznetsov.finance.model.Transaction;
import com.dwkuznetsov.finance.model.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository {
    /**
     * Сохранить новую транзакцию или обновить существующую
     * @param transaction транзакция для сохранения
     * @return сохраненная транзакция с присвоенным ID
     */
    Transaction save(Transaction transaction);

    /**
     * Найти транзакцию по ID
     * @param id идентификатор транзакции
     * @return Optional с транзакцией, если найдена
     */
    Optional<Transaction> findById(Long id);

    /**
     * Получить все транзакции
     * @return список всех транзакций
     */
    List<Transaction> findAll();

    /**
     * Удалить транзакцию по ID
     * @param id идентификатор транзакции
     * @return true если транзакция была удалена, false если не найдена
     */
    boolean deleteById(Long id);
    /**
     * Обновить существующую транзакцию
     * @param transaction транзакция с обновленными данными
     * @return обновленная транзакция
     * @throws IllegalArgumentException если транзакция не существует
     */
    Transaction update(Transaction transaction);

    /**
     * Найти транзакции по типу (доход/расход)
     * @param type тип транзакции
     * @return список транзакций заданного типа
     */
    List<Transaction> findByType(TransactionType type);

    /**
     * Найти транзакции по категории
     * @param category категория транзакций
     * @return список транзакций в заданной категории
     */
    List<Transaction> findByCategory(Category category);

    /**
     * Найти транзакции по ID категории
     * @param categoryId ID категории
     * @return список транзакций в категории
     */
    List<Transaction> findByCategoryId(Long categotyId);

    /**
     * Найти транзакции в диапазоне дат
     * @param startDate начальная дата (включительно)
     * @param endDate конечная дата (включительно)
     * @return список транзакций в диапазоне дат
     */
    List<Transaction> findByDateBeetween(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Найти транзакции за конкретный день
     * @param date день для поиска
     * @return список транзакций за день
     */
    List<Transaction> findByDate(LocalDate date);

    /**
     * Найти транзакции по описанию (поиск подстроки)
     * @param keyword ключевое слово для поиска в описании
     * @return список транзакций, содержащих keyword в описании
     */
    List<Transaction> findByDescriptionContaining(String keyword);

    /**
     * Найти транзакции с суммой больше указанной
     * @param amount минимальная сумма
     * @return список транзакций с суммой > amount
     */
    List<Transaction> findByAmountGreaterThan(BigDecimal amount);

    /**
     * Найти транзакции с суммой меньше указанной
     * @param amount максимальная сумма
     * @return список транзакций с суммой < amount
     */
    List<Transaction> findByAmountLessThan(BigDecimal amount);

    /**
     * Найти транзакции в диапазоне сумм
     * @param minAmount минимальная сумма
     * @param maxAmount максимальная сумма
     * @return список транзакций в диапазоне сумм
     */
    List<Transaction> findByAmountBetween(BigDecimal minAmount, BigDecimal maxAmount);




}
