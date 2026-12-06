package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabScanExecutionPolicyAttributesTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"deprecatedProperties\":[\"x\"]" + ","
            + "\"source\":{\"__typename\": \"GroupSecurityPolicySource\", \"inherited\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabScanExecutionPolicyAttributesTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.deprecatedProperties());
        values.add(selector.source(child -> child.on(
                GitLabGroupSecurityPolicySourceSelector.class, GitLabGroupSecurityPolicySourceSelector::inherited)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabScanExecutionPolicyAttributesTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabScanExecutionPolicyAttributesTypeSelectorImpl::new,
                GitLabScanExecutionPolicyAttributesTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), true);
    }
}
