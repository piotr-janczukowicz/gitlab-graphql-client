package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlameSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlobViewerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryBlobBlameFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabRepositoryBlobSelectorImplTest {

    private static final String RESPONSE = "{" + "\"archived\":true" + "," + "\"auxiliaryViewer\":{\"collapsed\": true}"
            + "," + "\"base64EncodedBlob\":\"x\"" + "," + "\"blame\":{\"firstLine\": \"x\"}" + ","
            + "\"blamePath\":\"x\"" + "," + "\"canCurrentUserPushToBranch\":true" + "," + "\"canModifyBlob\":true" + ","
            + "\"canModifyBlobWithWebIde\":true" + "," + "\"codeNavigationPath\":\"x\"" + ","
            + "\"codeOwners\":[{\"active\": true}]" + "," + "\"editBlobPath\":\"x\"" + ","
            + "\"environmentExternalUrlForRouteMap\":\"x\"" + "," + "\"environmentFormattedExternalUrl\":\"x\"" + ","
            + "\"externalStorage\":\"x\"" + "," + "\"externalStorageUrl\":\"x\"" + "," + "\"fileType\":\"x\"" + ","
            + "\"findFilePath\":\"x\"" + "," + "\"forkAndEditPath\":\"x\"" + "," + "\"forkAndViewPath\":\"x\"" + ","
            + "\"gitpodBlobUrl\":\"x\"" + "," + "\"historyPath\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"ideEditPath\":\"x\"" + "," + "\"ideForkAndEditPath\":\"x\"" + "," + "\"language\":\"x\"" + ","
            + "\"lfsOid\":\"x\"" + "," + "\"mode\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"oid\":\"x\"" + ","
            + "\"path\":\"x\"" + "," + "\"permalinkPath\":\"x\"" + "," + "\"pipelineEditorPath\":\"x\"" + ","
            + "\"plainData\":\"x\"" + "," + "\"projectBlobPathRoot\":\"x\"" + "," + "\"rawBlob\":\"x\"" + ","
            + "\"rawPath\":\"x\"" + "," + "\"rawSize\":\"1\"" + "," + "\"rawTextBlob\":\"x\"" + ","
            + "\"replacePath\":\"x\"" + "," + "\"richViewer\":{\"collapsed\": true}" + ","
            + "\"showDuoWorkflowAction\":true" + "," + "\"simpleViewer\":{\"collapsed\": true}" + "," + "\"size\":\"1\""
            + "," + "\"storedExternally\":true" + "," + "\"webPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabRepositoryBlobSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.archived());
        values.add(selector.auxiliaryViewer(GitLabBlobViewerSelector::collapsed));
        values.add(selector.base64EncodedBlob());
        values.add(selector.blame(
                GitLabRepositoryBlobBlameFilterBuilder.builder()
                        .fromLine(1)
                        .ignoreRevs(true)
                        .toLine(1)
                        .build(),
                GitLabBlameSelector::firstLine));
        values.add(selector.blamePath());
        values.add(selector.canCurrentUserPushToBranch());
        values.add(selector.canModifyBlob());
        values.add(selector.canModifyBlobWithWebIde());
        values.add(selector.codeNavigationPath());
        values.add(selector.codeOwners(GitLabUserCoreSelector::active));
        values.add(selector.editBlobPath());
        values.add(selector.environmentExternalUrlForRouteMap());
        values.add(selector.environmentFormattedExternalUrl());
        values.add(selector.externalStorage());
        values.add(selector.externalStorageUrl());
        values.add(selector.fileType());
        values.add(selector.findFilePath());
        values.add(selector.forkAndEditPath());
        values.add(selector.forkAndViewPath());
        values.add(selector.gitpodBlobUrl());
        values.add(selector.historyPath());
        values.add(selector.id());
        values.add(selector.ideEditPath());
        values.add(selector.ideForkAndEditPath());
        values.add(selector.language());
        values.add(selector.lfsOid());
        values.add(selector.mode());
        values.add(selector.name());
        values.add(selector.oid());
        values.add(selector.path());
        values.add(selector.permalinkPath());
        values.add(selector.pipelineEditorPath());
        values.add(selector.plainData());
        values.add(selector.projectBlobPathRoot());
        values.add(selector.rawBlob());
        values.add(selector.rawPath());
        values.add(selector.rawSize());
        values.add(selector.rawTextBlob());
        values.add(selector.replacePath());
        values.add(selector.richViewer(GitLabBlobViewerSelector::collapsed));
        values.add(selector.showDuoWorkflowAction());
        values.add(selector.simpleViewer(GitLabBlobViewerSelector::collapsed));
        values.add(selector.size());
        values.add(selector.storedExternally());
        values.add(selector.webPath());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabRepositoryBlobSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blame(GitLabBlameSelector::firstLine));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRepositoryBlobSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRepositoryBlobSelectorImpl::new,
                GitLabRepositoryBlobSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        true,
                        "x",
                        "x",
                        "x",
                        true,
                        true,
                        true,
                        "x",
                        List.of(true),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        BigInteger.ONE,
                        "x",
                        "x",
                        true,
                        true,
                        true,
                        BigInteger.ONE,
                        true,
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabRepositoryBlobSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRepositoryBlobSelectorImpl::new,
                GitLabRepositoryBlobSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
