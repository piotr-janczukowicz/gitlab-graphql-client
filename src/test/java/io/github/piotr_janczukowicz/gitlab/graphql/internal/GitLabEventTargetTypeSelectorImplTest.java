package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEventTargetTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"__typename\":\"Design\"" + "}";

    private static List<Object> readWithArguments(final GitLabEventTargetTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(GitLabDesignSelector.class, GitLabDesignSelector::description));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEventTargetTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabEventTargetTypeSelectorImpl::new,
                GitLabEventTargetTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
