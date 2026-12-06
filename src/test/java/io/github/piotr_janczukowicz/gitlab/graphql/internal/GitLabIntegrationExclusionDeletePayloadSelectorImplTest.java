package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIntegrationExclusionDeletePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"exclusions\":[{\"group\": {\"achievementsPath\": \"x\"}}]" + "}";

    private static List<Object> readWithArguments(final GitLabIntegrationExclusionDeletePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.exclusions(child -> child.group(GitLabGroupSelector::achievementsPath)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabIntegrationExclusionDeletePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabIntegrationExclusionDeletePayloadSelectorImpl::new,
                GitLabIntegrationExclusionDeletePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), List.of("x"));
    }
}
