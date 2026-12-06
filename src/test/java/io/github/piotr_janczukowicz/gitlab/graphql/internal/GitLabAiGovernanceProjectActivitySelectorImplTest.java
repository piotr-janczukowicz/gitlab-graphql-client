package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceProjectActivitySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"sessionCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabAiGovernanceProjectActivitySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.sessionCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceProjectActivitySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceProjectActivitySelectorImpl::new,
                GitLabAiGovernanceProjectActivitySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1);
    }
}
