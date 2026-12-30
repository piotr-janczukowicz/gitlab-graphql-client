package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianSigningKeyAlgorithm;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianSigningKeySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralDebianSigningKeySetDefaultPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"signingKey\":{\"algorithm\": \"RSA3072\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactCentralDebianSigningKeySetDefaultPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.signingKey(GitLabArtifactCentralDebianSigningKeySelector::algorithm));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralDebianSigningKeySetDefaultPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralDebianSigningKeySetDefaultPayloadSelectorImpl::new,
                GitLabArtifactCentralDebianSigningKeySetDefaultPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), GitLabArtifactCentralDebianSigningKeyAlgorithm.RSA3072);
    }
}
