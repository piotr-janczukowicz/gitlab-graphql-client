package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianSigningKeyAlgorithm;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralDebianSigningKeySelectorImplTest {

    private static final String RESPONSE = "{" + "\"algorithm\":\"RSA3072\"" + "," + "\"default\":true" + ","
            + "\"fingerprint\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"publicKey\":\"x\""
            + "," + "\"repositoriesCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralDebianSigningKeySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.algorithm());
        values.add(selector.isDefault());
        values.add(selector.fingerprint());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.publicKey());
        values.add(selector.repositoriesCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralDebianSigningKeySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralDebianSigningKeySelectorImpl::new,
                GitLabArtifactCentralDebianSigningKeySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(GitLabArtifactCentralDebianSigningKeyAlgorithm.RSA3072, true, "x", "x", "x", "x", 1);
    }
}
