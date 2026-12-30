package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileGssMinConfidence;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileImageSuffix;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecretDetectionConfigurationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"enableGss\":true" + "," + "\"excludedPaths\":[\"x\"]" + ","
            + "\"gssAnalyzerVersion\":\"x\"" + "," + "\"gssEnableGenericSecrets\":true" + ","
            + "\"gssMinConfidence\":\"LOW\"" + "," + "\"historicScan\":true" + "," + "\"imageSuffix\":\"DEFAULT\"" + ","
            + "\"logOptions\":\"x\"" + "," + "\"rulesetGitReference\":\"x\"" + "," + "\"runnerTags\":[\"x\"]" + ","
            + "\"secureAnalyzersPrefix\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSecretDetectionConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.enableGss());
        values.add(selector.excludedPaths());
        values.add(selector.gssAnalyzerVersion());
        values.add(selector.gssEnableGenericSecrets());
        values.add(selector.gssMinConfidence());
        values.add(selector.historicScan());
        values.add(selector.imageSuffix());
        values.add(selector.logOptions());
        values.add(selector.rulesetGitReference());
        values.add(selector.runnerTags());
        values.add(selector.secureAnalyzersPrefix());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecretDetectionConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecretDetectionConfigurationSelectorImpl::new,
                GitLabSecretDetectionConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        List.of("x"),
                        "x",
                        true,
                        GitLabSecurityScanProfileGssMinConfidence.LOW,
                        true,
                        GitLabSecurityScanProfileImageSuffix.DEFAULT,
                        "x",
                        "x",
                        List.of("x"),
                        "x");
    }
}
