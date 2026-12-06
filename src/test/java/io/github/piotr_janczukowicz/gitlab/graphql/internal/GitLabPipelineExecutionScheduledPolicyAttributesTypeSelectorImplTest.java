package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelineExecutionScheduledPolicyAttributesTypeSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"policyBlobFilePath\":\"x\"" + "," + "\"scheduleTimeWindowSeconds\":1" + ","
                    + "\"source\":{\"__typename\": \"GroupSecurityPolicySource\", \"inherited\": true}" + ","
                    + "\"warnings\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabPipelineExecutionScheduledPolicyAttributesTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.policyBlobFilePath());
        values.add(selector.scheduleTimeWindowSeconds());
        values.add(selector.source(child -> child.on(
                GitLabGroupSecurityPolicySourceSelector.class, GitLabGroupSecurityPolicySourceSelector::inherited)));
        values.add(selector.warnings());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelineExecutionScheduledPolicyAttributesTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelineExecutionScheduledPolicyAttributesTypeSelectorImpl::new,
                GitLabPipelineExecutionScheduledPolicyAttributesTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, true, List.of("x"));
    }
}
