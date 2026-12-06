package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageHelmDependencyTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageHelmMaintainerTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackageHelmMetadataTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"annotations\":\"text\"" + "," + "\"apiVersion\":\"x\"" + ","
            + "\"appVersion\":\"x\"" + "," + "\"condition\":\"x\"" + "," + "\"dependencies\":[{\"alias\": \"x\"}]" + ","
            + "\"deprecated\":true" + "," + "\"description\":\"x\"" + "," + "\"home\":\"x\"" + "," + "\"icon\":\"x\""
            + "," + "\"keywords\":[\"x\"]" + "," + "\"kubeVersion\":\"x\"" + ","
            + "\"maintainers\":[{\"email\": \"x\"}]" + "," + "\"name\":\"x\"" + "," + "\"sources\":[\"x\"]" + ","
            + "\"tags\":\"x\"" + "," + "\"type\":\"x\"" + "," + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPackageHelmMetadataTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.annotations());
        values.add(selector.apiVersion());
        values.add(selector.appVersion());
        values.add(selector.condition());
        values.add(selector.dependencies(GitLabPackageHelmDependencyTypeSelector::alias));
        values.add(selector.deprecated());
        values.add(selector.description());
        values.add(selector.home());
        values.add(selector.icon());
        values.add(selector.keywords());
        values.add(selector.kubeVersion());
        values.add(selector.maintainers(GitLabPackageHelmMaintainerTypeSelector::email));
        values.add(selector.name());
        values.add(selector.sources());
        values.add(selector.tags());
        values.add(selector.type());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackageHelmMetadataTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPackageHelmMetadataTypeSelectorImpl::new,
                GitLabPackageHelmMetadataTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabJson.of("text"),
                        "x",
                        "x",
                        "x",
                        List.of("x"),
                        true,
                        "x",
                        "x",
                        "x",
                        List.of("x"),
                        "x",
                        List.of("x"),
                        "x",
                        List.of("x"),
                        "x",
                        "x",
                        "x");
    }
}
