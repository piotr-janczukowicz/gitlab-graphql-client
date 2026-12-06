package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretsPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagementAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSecretsPermissionDeletePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"reason\":\"INELIGIBLE\"" + "," + "\"secretsPermission\":{\"actions\": [\"READ\"]}" + "}";

    private static List<Object> readWithArguments(
            final GitLabProjectSecretsPermissionDeletePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.reason());
        values.add(selector.secretsPermission(GitLabProjectSecretsPermissionSelector::actions));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectSecretsPermissionDeletePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectSecretsPermissionDeletePayloadSelectorImpl::new,
                GitLabProjectSecretsPermissionDeletePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        List.of("x"),
                        GitLabSecretsManagerWriteDenialReason.INELIGIBLE,
                        List.of(GitLabSecretsManagementAction.READ));
    }
}
