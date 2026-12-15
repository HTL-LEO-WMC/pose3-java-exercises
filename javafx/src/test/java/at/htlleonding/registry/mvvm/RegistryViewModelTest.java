package at.htlleonding.registry.mvvm;

import at.htlleonding.registry.model.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** No window, no FX thread: the view model is plain Java with properties. */
class RegistryViewModelTest {

    private StudentRepository mRepository;
    private RegistryViewModel mViewModel;

    @BeforeEach
    void setUp() {
        mRepository = new StudentRepository();
        mViewModel = new RegistryViewModel(mRepository);
    }

    @Test
    void addIsDisabledWhileTheFormIsIncomplete() {
        assertTrue(mViewModel.addDisabledProperty().get());

        mViewModel.nameProperty().set("Ada Lovelace");
        mViewModel.emailProperty().set("ada@example.org");
        assertTrue(mViewModel.addDisabledProperty().get());          // class still missing

        mViewModel.schoolClassProperty().set("3AHIF");
        assertFalse(mViewModel.addDisabledProperty().get());
    }

    @Test
    void addSavesTheStudentAndClearsTheForm() {
        mViewModel.nameProperty().set("Ada Lovelace");
        mViewModel.emailProperty().set("ada@example.org");
        mViewModel.schoolClassProperty().set("3AHIF");

        mViewModel.add();

        assertEquals(1, mRepository.findAll().size());
        assertEquals("Ada Lovelace", mRepository.findAll().get(0).getName());
        assertEquals("Added Ada Lovelace", mViewModel.statusProperty().get());
        assertEquals("", mViewModel.nameProperty().get());
        assertEquals(1, mViewModel.getStudents().size());
    }
}
