package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyViolationDetailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGovernPolicySelectorImplTest {

    private static final String TEXT = "text";

    private static final String RESPONSE = "{" + "\"actions\":[\"text\"]" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"description\":\"x\"" + ","
            + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"id\":\"x\"" + "," + "\"inherited\":true" + ","
            + "\"lifecycleState\":\"x\"" + "," + "\"mode\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"namespaceId\":1"
            + "," + "\"organizationId\":1" + "," + "\"policyRego\":\"x\"" + "," + "\"policyScope\":\"text\"" + ","
            + "\"rules\":[\"text\"]" + "," + "\"scopeDimensions\":[\"x\"]" + "," + "\"scopeRego\":\"x\"" + ","
            + "\"triggerType\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"version\":1" + ","
            + "\"violationDetails\":[{\"expected\": \"text\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabGovernPolicySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actions());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.id());
        values.add(selector.inherited());
        values.add(selector.lifecycleState());
        values.add(selector.mode());
        values.add(selector.name());
        values.add(selector.namespaceId());
        values.add(selector.organizationId());
        values.add(selector.policyRego());
        values.add(selector.policyScope());
        values.add(selector.rules());
        values.add(selector.scopeDimensions());
        values.add(selector.scopeRego());
        values.add(selector.triggerType());
        values.add(selector.updatedAt());
        values.add(selector.version());
        values.add(selector.violationDetails(GitLabGovernPolicyViolationDetailSelector::expected));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGovernPolicySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabGovernPolicySelectorImpl::new, GitLabGovernPolicySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(GitLabJson.of(TEXT)),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        "x",
                        1,
                        1,
                        "x",
                        GitLabJson.of(TEXT),
                        List.of(GitLabJson.of(TEXT)),
                        List.of("x"),
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1,
                        List.of(GitLabJson.of(TEXT)));
    }
}
