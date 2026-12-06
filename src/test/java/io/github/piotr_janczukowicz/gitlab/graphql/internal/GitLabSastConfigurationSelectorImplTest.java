package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileAdvancedSastPartialScan;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileImageSuffix;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSastConfigurationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"advancedSastPartialScan\":\"DIFFERENTIAL\"" + ","
            + "\"analyzerImageTag\":\"x\"" + "," + "\"excludedAnalyzers\":[\"x\"]" + "," + "\"excludedPaths\":[\"x\"]"
            + "," + "\"gitlabAdvSastIncrScan\":true" + "," + "\"imageSuffix\":\"DEFAULT\"" + ","
            + "\"runnerTags\":[\"x\"]" + "," + "\"secureAnalyzersPrefix\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSastConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.advancedSastPartialScan());
        values.add(selector.analyzerImageTag());
        values.add(selector.excludedAnalyzers());
        values.add(selector.excludedPaths());
        values.add(selector.gitlabAdvSastIncrScan());
        values.add(selector.imageSuffix());
        values.add(selector.runnerTags());
        values.add(selector.secureAnalyzersPrefix());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSastConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSastConfigurationSelectorImpl::new,
                GitLabSastConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabSecurityScanProfileAdvancedSastPartialScan.DIFFERENTIAL,
                        "x",
                        List.of("x"),
                        List.of("x"),
                        true,
                        GitLabSecurityScanProfileImageSuffix.DEFAULT,
                        List.of("x"),
                        "x");
    }
}
