package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataExampleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataRootSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataSubmoduleSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTerraformModuleMetadataFieldsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"examples\":[{\"name\": \"x\"}]" + ","
            + "\"root\":{\"readme\": \"x\"}" + "," + "\"submodules\":[{\"name\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabTerraformModuleMetadataFieldsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.examples(GitLabTerraformModuleMetadataExampleSelector::name));
        values.add(selector.root(GitLabTerraformModuleMetadataRootSelector::readme));
        values.add(selector.submodules(GitLabTerraformModuleMetadataSubmoduleSelector::name));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTerraformModuleMetadataFieldsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTerraformModuleMetadataFieldsSelectorImpl::new,
                GitLabTerraformModuleMetadataFieldsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), "x", List.of("x"));
    }
}
