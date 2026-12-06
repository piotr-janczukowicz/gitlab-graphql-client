package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNamespaceProjectStatisticsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"buildArtifactsSize\":1.5" + "," + "\"lfsObjectsSize\":1.5" + "," + "\"packagesSize\":1.5" + ","
                    + "\"pipelineArtifactsSize\":1.5" + "," + "\"repositorySize\":1.5" + "," + "\"snippetsSize\":1.5"
                    + "," + "\"storageSize\":1.5" + "," + "\"uploadsSize\":1.5" + "," + "\"wikiSize\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabNamespaceProjectStatisticsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.buildArtifactsSize());
        values.add(selector.lfsObjectsSize());
        values.add(selector.packagesSize());
        values.add(selector.pipelineArtifactsSize());
        values.add(selector.repositorySize());
        values.add(selector.snippetsSize());
        values.add(selector.storageSize());
        values.add(selector.uploadsSize());
        values.add(selector.wikiSize());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNamespaceProjectStatisticsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabNamespaceProjectStatisticsSelectorImpl::new,
                GitLabNamespaceProjectStatisticsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5);
    }
}
