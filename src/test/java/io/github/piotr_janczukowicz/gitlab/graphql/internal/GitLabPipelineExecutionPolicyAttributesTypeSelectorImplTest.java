package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelineExecutionPolicyAttributesTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"policyBlobFilePath\":\"x\"" + ","
            + "\"source\":{\"__typename\": \"GroupSecurityPolicySource\", \"inherited\": true}" + ","
            + "\"warnings\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabPipelineExecutionPolicyAttributesTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.policyBlobFilePath());
        values.add(selector.source(child -> child.on(
                GitLabGroupSecurityPolicySourceSelector.class, GitLabGroupSecurityPolicySourceSelector::inherited)));
        values.add(selector.warnings());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelineExecutionPolicyAttributesTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelineExecutionPolicyAttributesTypeSelectorImpl::new,
                GitLabPipelineExecutionPolicyAttributesTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, List.of("x"));
    }
}
