package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRunnerPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"assignRunner\":true" + "," + "\"deleteRunner\":true" + ","
            + "\"readRunner\":true" + "," + "\"updateRunner\":true" + "}";

    private static List<Object> readWithArguments(final GitLabRunnerPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assignRunner());
        values.add(selector.deleteRunner());
        values.add(selector.readRunner());
        values.add(selector.updateRunner());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRunnerPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRunnerPermissionsSelectorImpl::new,
                GitLabRunnerPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true);
    }
}
