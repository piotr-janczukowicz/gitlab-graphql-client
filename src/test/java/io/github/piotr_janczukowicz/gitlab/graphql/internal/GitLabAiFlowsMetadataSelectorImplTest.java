package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowCapabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiFlowsMetadataSelectorImplTest {

    private static final String RESPONSE = "{" + "\"capabilities\":[{\"metadata\": \"text\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabAiFlowsMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.capabilities(GitLabAiFlowCapabilitySelector::metadata));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiFlowsMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiFlowsMetadataSelectorImpl::new,
                GitLabAiFlowsMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(GitLabJson.of("text")));
    }
}
