package uk.gov.hmcts.pdm.business.entities;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.orm.jpa.EntityManagerProxy;
import uk.gov.hmcts.pdm.business.entities.xhbconfigprop.XhbConfigPropDao;
import uk.gov.hmcts.pdm.business.entities.xhbconfigprop.XhbConfigPropRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SuppressWarnings("PMD.CloseResource")
class AbstractRepositorySpringTransactionTest {

    private EntityManagerProxy entityManager;
    private XhbConfigPropRepository repository;
    private XhbConfigPropDao dao;

    @BeforeEach
    void setUp() {
        entityManager = mock(EntityManagerProxy.class);
        repository = new XhbConfigPropRepository(entityManager);
        dao = mock(XhbConfigPropDao.class);
        when(entityManager.isOpen()).thenReturn(true);
    }

    @Test
    void shouldSaveUsingSpringManagedEntityManager() {
        repository.save(dao);

        verify(entityManager).persist(dao);
        verify(entityManager, never()).close();
    }

    @Test
    void shouldUpdateUsingSpringManagedEntityManager() {
        final XhbConfigPropDao mergedDao = mock(XhbConfigPropDao.class);
        when(entityManager.merge(dao)).thenReturn(mergedDao);

        final Optional<XhbConfigPropDao> result = repository.update(dao);

        assertSame(mergedDao, result.orElseThrow(), "Updated DAO is not equal");
        verify(mergedDao, never()).getVersion();
        verify(mergedDao, never()).setVersion(anyInt());
        verify(entityManager, never()).close();
    }

    @Test
    void shouldDeleteUsingSpringManagedEntityManager() {
        final XhbConfigPropDao mergedDao = mock(XhbConfigPropDao.class);
        when(entityManager.merge(dao)).thenReturn(mergedDao);

        repository.delete(Optional.of(dao));

        verify(entityManager).remove(mergedDao);
        verify(entityManager, never()).close();
    }
}
