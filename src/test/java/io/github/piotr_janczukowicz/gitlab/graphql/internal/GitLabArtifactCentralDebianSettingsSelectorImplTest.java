package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralDebianSettingsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"secondarySigningKeyFingerprint\":\"x\"" + "," + "\"secondarySigningKeyId\":\"x\"" + ","
                    + "\"signingKeyFingerprint\":\"x\"" + "," + "\"signingKeyId\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralDebianSettingsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.secondarySigningKeyFingerprint());
        values.add(selector.secondarySigningKeyId());
        values.add(selector.signingKeyFingerprint());
        values.add(selector.signingKeyId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralDebianSettingsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralDebianSettingsSelectorImpl::new,
                GitLabArtifactCentralDebianSettingsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x");
    }
}
