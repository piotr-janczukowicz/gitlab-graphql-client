package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataExampleSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTerraformModuleMetadataSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"fields\":{\"examples\": [{\"name\": \"x\"}]}"
                    + "," + "\"id\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabTerraformModuleMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.fields(child -> child.examples(GitLabTerraformModuleMetadataExampleSelector::name)));
        values.add(selector.id());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTerraformModuleMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTerraformModuleMetadataSelectorImpl::new,
                GitLabTerraformModuleMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        List.of("x"),
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
