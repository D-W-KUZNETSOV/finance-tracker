package com.dwkuznetsov.finance.repository;

import com.dwkuznetsov.finance.model.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository {

    /**
     * Сохраняет новую категорию или обновляет существующую.
     * При сохранении новой категории (id == null) генерирует уникальный ID.
     * При обновлении существующей категории заменяет данные по указанному ID.
     *
     * @param category категория для сохранения (не может быть null)
     * @return сохраненная категория с присвоенным/обновленным ID
     * @throws IllegalArgumentException если category == null
     */
    Category save(Category category);

    /**
     * Находит категорию по её уникальному идентификатору.
     *
     * @param id уникальный идентификатор категории (не может быть null)
     * @return Optional с категорией, если найдена, иначе Optional.empty()
     * @throws IllegalArgumentException если id == null
     */
    Optional<Category> findById(Long id);

    /**
     * Возвращает список всех категорий в репозитории.
     * Если категорий нет, возвращает пустой список (не null).
     *
     * @return список всех категорий, может быть пустым
     */
    List<Category> findAll();

    /**
     * Удаляет категорию по её идентификатору.
     * Если категория не найдена, метод возвращает false без исключения.
     *
     * @param id идентификатор категории для удаления (не может быть null)
     * @return true если категория была найдена и удалена, false если не найдена
     * @throws IllegalArgumentException если id == null
     */
    boolean deleteById(Long id);

    /**
     * Находит категорию по её названию.
     * Поиск выполняется с учётом регистра (case-sensitive).
     *
     * @param name название категории для поиска (не может быть null или пустым)
     * @return Optional с категорией, если найдена, иначе Optional.empty()
     * @throws IllegalArgumentException если name == null или пустое
     */
    Optional<Category> findByName(String name);

    /**
     * Проверяет существование категории с указанным ID.
     *
     * @param id идентификатор категории для проверки (не может быть null)
     * @return true если категория существует, false если нет
     * @throws IllegalArgumentException если id == null
     */
    boolean existsById(Long id);

    /**
     * Проверяет существование категории с указанным названием.
     *
     * @param name название категории для проверки (не может быть null или пустым)
     * @return true если категория с таким названием существует, false если нет
     * @throws IllegalArgumentException если name == null или пустое
     */
    boolean existsByName(String name);

    /**
     * Возвращает количество категорий в репозитории.
     *
     * @return общее количество категорий
     */
    long count();

    /**
     * Находит категории, название которых содержит указанную подстроку.
     * Поиск выполняется без учёта регистра (case-insensitive).
     *
     * @param namePart часть названия для поиска (не может быть null)
     * @return список категорий, содержащих указанную подстроку в названии
     * @throws IllegalArgumentException если namePart == null
     */
    List<Category> findByNameContaining(String namePart);

    /**
     * Удаляет все категории из репозитория.
     * Внимание: Этот метод удаляет все данные без возможности восстановления.
     *
     * @return количество удалённых категорий
     */
    long deleteAll();
}
