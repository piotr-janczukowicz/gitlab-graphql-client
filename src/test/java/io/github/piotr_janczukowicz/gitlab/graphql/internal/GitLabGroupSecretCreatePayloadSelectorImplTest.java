package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupSecretCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"groupSecret\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"reason\":\"INELIGIBLE\"" + "}";

    private static List<Object> readWithArguments(final GitLabGroupSecretCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.groupSecret(GitLabGroupSecretSelector::createdAt));
        values.add(selector.reason());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupSecretCreatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGroupSecretCreatePayloadSelectorImpl::new,
                GitLabGroupSecretCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        List.of("x"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabSecretsManagerWriteDenialReason.INELIGIBLE);
    }
}
