package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategorySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityCategoryUpdatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"securityCategory\":{\"description\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityCategoryUpdatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.securityCategory(GitLabSecurityCategorySelector::description));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityCategoryUpdatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityCategoryUpdatePayloadSelectorImpl::new,
                GitLabSecurityCategoryUpdatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x");
    }
}
