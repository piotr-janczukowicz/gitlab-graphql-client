package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createSnippet\":true" + "}";

    private static List<Object> readWithArguments(final GitLabUserPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createSnippet());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUserPermissionsSelectorImpl::new,
                GitLabUserPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
