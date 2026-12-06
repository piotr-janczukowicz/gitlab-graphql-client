package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPathLockPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"deletePathLock\":true" + "," + "\"destroyPathLock\":true" + "}";

    private static List<Object> readWithArguments(final GitLabPathLockPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.deletePathLock());
        values.add(selector.destroyPathLock());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPathLockPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPathLockPermissionsSelectorImpl::new,
                GitLabPathLockPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true);
    }
}
