package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsManagerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupSecretsManagerDeprovisionPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"groupSecretsManager\":{\"readOnly\": true}" + "," + "\"reason\":\"INELIGIBLE\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabGroupSecretsManagerDeprovisionPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.groupSecretsManager(GitLabGroupSecretsManagerSelector::readOnly));
        values.add(selector.reason());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupSecretsManagerDeprovisionPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGroupSecretsManagerDeprovisionPayloadSelectorImpl::new,
                GitLabGroupSecretsManagerDeprovisionPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), true, GitLabSecretsManagerWriteDenialReason.INELIGIBLE);
    }
}
