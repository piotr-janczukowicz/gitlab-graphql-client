package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTimelogPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adminTimelog\":true" + "," + "\"deleteTimelog\":true" + "}";

    private static List<Object> readWithArguments(final GitLabTimelogPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminTimelog());
        values.add(selector.deleteTimelog());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTimelogPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTimelogPermissionsSelectorImpl::new,
                GitLabTimelogPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true);
    }
}
