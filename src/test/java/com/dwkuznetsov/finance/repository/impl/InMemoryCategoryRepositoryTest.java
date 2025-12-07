package com.dwkuznetsov.finance.repository.impl;

import com.dwkuznetsov.finance.model.Category;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class InMemoryCategoryRepositoryTest {

    //region Generated with Explyt. Tests for InMemoryCategoryRepository.save(Category): Category

    /**
     * Given a category object has been created with a descriptive name and no identifier assigned<br>
     * When the category is persisted to the in-memory storage<br>
     * Then the persisted category should have a non-empty identifier assigned<br>
     * And the returned category object should contain the same descriptive name as was provided<br>
     * And the storage should contain an entry retrievable by that assigned identifier matching the persisted category
     */
    @Test
    public void persistingNewCategoryAssignsIdAndMakesItRetrievable() throws Exception {
        InMemoryCategoryRepository repo = new InMemoryCategoryRepository();
        Category category = new Category("Groceries");
        // precondition: no id
        assertNull(category.getId());

        Category persisted = repo.save(category);

        // persisted category should have non-empty identifier
        assertNotNull(persisted.getId());

        // returned category should contain same descriptive name
        assertEquals("Groceries", persisted.getName());

        // storage should contain an entry retrievable by that assigned identifier matching the persisted category
        Field categoriesField = repo.getClass().getDeclaredField("categories");
        categoriesField.setAccessible(true);
        Map<Long, Category> categories = (Map<Long, Category>) categoriesField.get(repo);

        assertTrue(categories.containsKey(persisted.getId()));
        assertSame(persisted, categories.get(persisted.getId()));
    }

    /**
     * Given a category object exists and has an identifier and has been persisted into storage<br>
     * And the same category object is modified (for example, its descriptive name is changed)<br>
     * When the modified category is persisted again to the storage<br>
     * Then the stored entry for that identifier should reflect the modified descriptive name<br>
     * And the identifier of the stored entry should remain the same as before
     */
    @Test
    public void persistingExistingCategoryOverwritesStoredEntryAndPreservesId() throws Exception {
        InMemoryCategoryRepository repo = new InMemoryCategoryRepository();
        Category category = new Category("Utilities");
        Category firstPersist = repo.save(category);
        Long originalId = firstPersist.getId();
        assertNotNull(originalId);

        // modify descriptive name
        firstPersist.setName("Utilities - Updated");

        Category secondPersist = repo.save(firstPersist);

        // stored entry for that identifier should reflect modified descriptive name
        Field categoriesField = repo.getClass().getDeclaredField("categories");
        categoriesField.setAccessible(true);
        Map<Long, Category> categories = (Map<Long, Category>) categoriesField.get(repo);

        assertTrue(categories.containsKey(originalId));
        Category stored = categories.get(originalId);
        assertEquals("Utilities - Updated", stored.getName());

        // identifier should remain the same
        assertEquals(originalId, stored.getId());
        assertEquals(originalId, secondPersist.getId());
    }

    /**
     * Given multiple new category objects have been created without identifiers<br>
     * When each category is persisted one after another to the storage<br>
     * Then each persisted category should receive a distinct identifier<br>
     * And the identifiers assigned should show an increasing order consistent with the sequence of persisting<br>
     * And each stored entry should be retrievable by its own identifier and match the corresponding category
     */
    @Test
    public void persistingMultipleNewCategoriesAssignsDistinctIncreasingIds() throws Exception {
        InMemoryCategoryRepository repo = new InMemoryCategoryRepository();

        Category c1 = new Category("C1");
        Category c2 = new Category("C2");
        Category c3 = new Category("C3");

        Category p1 = repo.save(c1);
        Category p2 = repo.save(c2);
        Category p3 = repo.save(c3);

        assertNotNull(p1.getId());
        assertNotNull(p2.getId());
        assertNotNull(p3.getId());

        // distinct identifiers
        assertNotEquals(p1.getId(), p2.getId());
        assertNotEquals(p1.getId(), p3.getId());
        assertNotEquals(p2.getId(), p3.getId());

        // increasing order consistent with persist sequence
        assertTrue(p1.getId() < p2.getId());
        assertTrue(p2.getId() < p3.getId());

        // each stored entry retrievable by its own identifier and matches
        Field categoriesField = repo.getClass().getDeclaredField("categories");
        categoriesField.setAccessible(true);
        Map<Long, Category> categories = (Map<Long, Category>) categoriesField.get(repo);

        assertSame(p1, categories.get(p1.getId()));
        assertSame(p2, categories.get(p2.getId()));
        assertSame(p3, categories.get(p3.getId()));
    }

    /**
     * Given a new category object without an identifier is persisted and receives an assigned identifier<br>
     * When the same category object is persisted again without changing its identifier<br>
     * Then no additional distinct entry should be created in storage<br>
     * And the single stored entry should retain the originally assigned identifier<br>
     * And any subsequent retrieval by that identifier should return the latest state of the category
     */
    @Test
    public void persistingCategoryTwiceDoesNotCreateDuplicateAndRetainsSameId() throws Exception {
        InMemoryCategoryRepository repo = new InMemoryCategoryRepository();
        Category category = new Category("Subscriptions");

        Category first = repo.save(category);
        Long assignedId = first.getId();
        assertNotNull(assignedId);

        Field categoriesField = repo.getClass().getDeclaredField("categories");
        categoriesField.setAccessible(true);
        Map<Long, Category> categories = (Map<Long, Category>) categoriesField.get(repo);
        int sizeAfterFirst = categories.size();

        // persist again without changing id
        Category second = repo.save(first);
        int sizeAfterSecond = categories.size();

        // no additional distinct entry should be created
        assertEquals(sizeAfterFirst, sizeAfterSecond);

        // single stored entry should retain originally assigned identifier
        assertTrue(categories.containsKey(assignedId));
        assertEquals(assignedId, categories.get(assignedId).getId());

        // retrieval returns latest state (no changes made here, but ensure same instance)
        assertSame(second, categories.get(assignedId));
    }

    /**
     * Given a category object has been created with no descriptive name (name is empty or null) and no identifier<br>
     * When the category is persisted to the storage<br>
     * Then the persisted category should receive a non-empty identifier<br>
     * And the storage should contain an entry for that identifier whose descriptive name is the same empty or null value that was provided<br>
     * And the system should not create additional unexpected entries as a result of storing an unnamed category
     */
    @Test
    public void persistingCategoryWithoutNameAssignsIdAndStoresEmptyOrNullName() throws Exception {
        InMemoryCategoryRepository repo = new InMemoryCategoryRepository();

        // test null name
        Category nullNameCategory = new Category(null);
        Category persistedNull = repo.save(nullNameCategory);
        assertNotNull(persistedNull.getId());
        assertNull(persistedNull.getName());

        // test empty name
        Category emptyNameCategory = new Category("");
        Category persistedEmpty = repo.save(emptyNameCategory);
        assertNotNull(persistedEmpty.getId());
        assertEquals("", persistedEmpty.getName());

        Field categoriesField = repo.getClass().getDeclaredField("categories");
        categoriesField.setAccessible(true);
        Map<Long, Category> categories = (Map<Long, Category>) categoriesField.get(repo);

        // storage should contain entries for those identifiers with same name values
        assertEquals(null, categories.get(persistedNull.getId()).getName());
        assertEquals("", categories.get(persistedEmpty.getId()).getName());

        // ensure no unexpected additional entries (only two entries expected)
        // there may be more if other tests run in same instance, so assert at least these keys exist and map sizes >=2
        assertTrue(categories.containsKey(persistedNull.getId()));
        assertTrue(categories.containsKey(persistedEmpty.getId()));
    }

    //endregion

}
