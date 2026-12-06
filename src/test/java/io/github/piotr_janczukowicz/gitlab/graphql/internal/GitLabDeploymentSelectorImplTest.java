package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSummaryStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentTagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDeploymentSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"approvalSummary\":{\"status\": \"APPROVED\"}" + ","
            + "\"approvals\":[{\"comment\": \"x\"}]" + "," + "\"commit\":{\"authorEmail\": \"x\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"finishedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"id\":\"x\"" + "," + "\"iid\":\"x\"" + "," + "\"job\":{\"active\": true}" + ","
            + "\"pendingApprovalCount\":1" + "," + "\"ref\":\"x\"" + "," + "\"refPath\":\"x\"" + "," + "\"sha\":\"x\""
            + "," + "\"status\":\"CREATED\"" + "," + "\"tag\":true" + "," + "\"tags\":[{\"name\": \"x\"}]" + ","
            + "\"triggerer\":{\"active\": true}" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"userPermissions\":{\"approveDeployment\": true}" + "," + "\"webPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDeploymentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.approvalSummary(GitLabDeploymentApprovalSummarySelector::status));
        values.add(selector.approvals(GitLabDeploymentApprovalSelector::comment));
        values.add(selector.commit(GitLabCommitSelector::authorEmail));
        values.add(selector.createdAt());
        values.add(selector.finishedAt());
        values.add(selector.id());
        values.add(selector.iid());
        values.add(selector.job(GitLabCiJobSelector::active));
        values.add(selector.pendingApprovalCount());
        values.add(selector.ref());
        values.add(selector.refPath());
        values.add(selector.sha());
        values.add(selector.status());
        values.add(selector.tag());
        values.add(selector.tags(GitLabDeploymentTagSelector::name));
        values.add(selector.triggerer(GitLabUserCoreSelector::active));
        values.add(selector.updatedAt());
        values.add(selector.userPermissions(GitLabDeploymentPermissionsSelector::approveDeployment));
        values.add(selector.webPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDeploymentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDeploymentSelectorImpl::new, GitLabDeploymentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabDeploymentApprovalSummaryStatus.APPROVED,
                        List.of("x"),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        true,
                        1,
                        "x",
                        "x",
                        "x",
                        GitLabDeploymentStatus.CREATED,
                        true,
                        List.of("x"),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x");
    }
}
