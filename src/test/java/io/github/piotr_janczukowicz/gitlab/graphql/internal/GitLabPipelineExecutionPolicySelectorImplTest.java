package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScopeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelineExecutionPolicySelectorImplTest {

    private static final String RESPONSE = "{" + "\"csp\":true" + "," + "\"description\":\"x\"" + ","
            + "\"editPath\":\"x\"" + "," + "\"enabled\":true" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"policyBlobFilePath\":\"x\"" + "," + "\"policyConfigurationId\":\"x\"" + ","
            + "\"policyScope\":{\"excludingArchivedProjects\": true}" + ","
            + "\"source\":{\"__typename\": \"GroupSecurityPolicySource\", \"inherited\": true}" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"warnings\":[\"x\"]" + "," + "\"yaml\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPipelineExecutionPolicySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.csp());
        values.add(selector.description());
        values.add(selector.editPath());
        values.add(selector.enabled());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.policyBlobFilePath());
        values.add(selector.policyConfigurationId());
        values.add(selector.policyScope(GitLabPolicyScopeSelector::excludingArchivedProjects));
        values.add(selector.source(child -> child.on(
                GitLabGroupSecurityPolicySourceSelector.class, GitLabGroupSecurityPolicySourceSelector::inherited)));
        values.add(selector.updatedAt());
        values.add(selector.warnings());
        values.add(selector.yaml());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelineExecutionPolicySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelineExecutionPolicySelectorImpl::new,
                GitLabPipelineExecutionPolicySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        List.of("x"),
                        "x");
    }
}
