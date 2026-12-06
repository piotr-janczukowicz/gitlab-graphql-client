package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSecretCreateFromLeakedTokenPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"projectSecret\":{\"branch\": \"x\"}" + "," + "\"reason\":\"INELIGIBLE\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabProjectSecretCreateFromLeakedTokenPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.projectSecret(GitLabProjectSecretSelector::branch));
        values.add(selector.reason());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectSecretCreateFromLeakedTokenPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectSecretCreateFromLeakedTokenPayloadSelectorImpl::new,
                GitLabProjectSecretCreateFromLeakedTokenPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x", GitLabSecretsManagerWriteDenialReason.INELIGIBLE);
    }
}
