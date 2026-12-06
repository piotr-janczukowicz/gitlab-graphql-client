package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceUserActivitySelectorImplTest {

    private static final String RESPONSE = "{" + "\"sessionCount\":1" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabAiGovernanceUserActivitySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.sessionCount());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceUserActivitySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceUserActivitySelectorImpl::new,
                GitLabAiGovernanceUserActivitySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, true);
    }
}
