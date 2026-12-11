package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSigningKeyAlgorithm;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSigningKeySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralRpmSigningKeyCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"signingKey\":{\"algorithm\": \"RSA3072\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactCentralRpmSigningKeyCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.signingKey(GitLabArtifactCentralRpmSigningKeySelector::algorithm));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralRpmSigningKeyCreatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralRpmSigningKeyCreatePayloadSelectorImpl::new,
                GitLabArtifactCentralRpmSigningKeyCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), GitLabArtifactCentralRpmSigningKeyAlgorithm.RSA3072);
    }
}
