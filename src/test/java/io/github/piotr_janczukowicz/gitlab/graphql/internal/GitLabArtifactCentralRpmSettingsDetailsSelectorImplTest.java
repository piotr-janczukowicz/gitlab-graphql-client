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
class GitLabArtifactCentralRpmSettingsDetailsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"secondarySigningKey\":{\"algorithm\": \"RSA3072\"}" + ","
            + "\"secondarySigningKeyFingerprint\":\"x\"" + "," + "\"secondarySigningKeyId\":\"x\"" + ","
            + "\"signingKey\":{\"algorithm\": \"RSA3072\"}" + "," + "\"signingKeyFingerprint\":\"x\"" + ","
            + "\"signingKeyId\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralRpmSettingsDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.secondarySigningKey(GitLabArtifactCentralRpmSigningKeySelector::algorithm));
        values.add(selector.secondarySigningKeyFingerprint());
        values.add(selector.secondarySigningKeyId());
        values.add(selector.signingKey(GitLabArtifactCentralRpmSigningKeySelector::algorithm));
        values.add(selector.signingKeyFingerprint());
        values.add(selector.signingKeyId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralRpmSettingsDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralRpmSettingsDetailsSelectorImpl::new,
                GitLabArtifactCentralRpmSettingsDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabArtifactCentralRpmSigningKeyAlgorithm.RSA3072,
                        "x",
                        "x",
                        GitLabArtifactCentralRpmSigningKeyAlgorithm.RSA3072,
                        "x",
                        "x");
    }
}
