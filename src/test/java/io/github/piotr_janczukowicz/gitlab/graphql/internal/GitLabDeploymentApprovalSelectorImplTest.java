package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsApprovalStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDeploymentApprovalSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"comment\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"status\":\"APPROVED\""
                    + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabDeploymentApprovalSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.comment());
        values.add(selector.createdAt());
        values.add(selector.status());
        values.add(selector.updatedAt());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDeploymentApprovalSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDeploymentApprovalSelectorImpl::new,
                GitLabDeploymentApprovalSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabDeploymentsApprovalStatus.APPROVED,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true);
    }
}
